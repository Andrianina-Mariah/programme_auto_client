
package com.example.client.consumer;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import com.example.client.api.PatientApiClient;
import com.example.client.model.Patient;
import com.example.client.qr.QRCodeGenerator;
import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

public class PatientErrorConsumer {

    private static final String ERROR_QUEUE = "patient-queue-erreurs";
    private static final String DEAD_QUEUE = "patient-queue-dead";

    private static final int MAX_ATTEMPTS = 3;

    public static void main(String[] args) throws Exception {

        // Connexion à RabbitMQ
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);
        factory.setUsername("guest");
        factory.setPassword("guest");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        // Déclarer les files
        channel.queueDeclare(ERROR_QUEUE, true, false, false, null);
        channel.queueDeclare(DEAD_QUEUE, true, false, false, null);

        // Préparer les outils existants
        PatientApiClient apiClient = new PatientApiClient();
        QRCodeGenerator qrGenerator = new QRCodeGenerator();

        System.out.println("Consumer d'erreurs en attente...");

        DeliverCallback callback = (consumerTag, delivery) -> {

            String message = new String(delivery.getBody(), "UTF-8");

            long deliveryTag = delivery.getEnvelope().getDeliveryTag();

            Map<String, Object> headers =
                    delivery.getProperties().getHeaders();

            int attempts = 0;

            if (headers != null && headers.get("x-retry-count") != null) {
                attempts = ((Number) headers.get("x-retry-count")).intValue();
            }

            try {
                Long id = Long.parseLong(message);

                // Récupérer le patient depuis l'API
                Patient patient = apiClient.getPatientById(id);

                // Créer le dossier du patient
                Path dossier = Path.of(
                        "cdn", "patient", String.valueOf(id)
                );

                Files.createDirectories(dossier);

                // Générer le QR code
                Path qrCode = dossier.resolve("qr-code.jpeg");

                if (!Files.exists(qrCode)) {
                    qrGenerator.genererQRCode(id, qrCode.toString());
                }

                System.out.println(
                        "Patient " + id + " traité avec succès."
                );

                channel.basicAck(deliveryTag, false);

            } catch (Exception e) {

                System.err.println(
                        "Échec du traitement de " + message
                );

                try {
                    Map<String, Object> newHeaders = new HashMap<>();

                    if (headers != null) {
                        newHeaders.putAll(headers);
                    }

                    attempts++;

                    newHeaders.put("x-retry-count", attempts);

                    AMQP.BasicProperties properties =
                            new AMQP.BasicProperties.Builder()
                                    .deliveryMode(2)
                                    .headers(newHeaders)
                                    .build();

                    String destination = attempts < MAX_ATTEMPTS
                            ? ERROR_QUEUE
                            : DEAD_QUEUE;

                    channel.basicPublish(
                            "",
                            destination,
                            properties,
                            delivery.getBody()
                    );

                    channel.basicAck(deliveryTag, false);

                    System.out.println(
                            "Tentative " + attempts
                            + " : message envoyé vers " + destination
                    );

                } catch (Exception erreurEnvoi) {

                    System.err.println(
                            "Erreur de transfert : "
                            + erreurEnvoi.getMessage()
                    );

                    channel.basicNack(deliveryTag, false, true);
                }
            }
        };

        channel.basicConsume(
                ERROR_QUEUE,
                false,
                callback,
                consumerTag -> {}
        );
    }
}
