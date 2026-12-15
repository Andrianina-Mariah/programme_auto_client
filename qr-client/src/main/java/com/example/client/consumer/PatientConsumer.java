
package com.example.client.consumer;

import java.nio.file.Files;
import java.nio.file.Path;

import com.example.client.api.PatientApiClient;
import com.example.client.model.Patient;
import com.example.client.qr.QRCodeGenerator;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;
import com.rabbitmq.client.MessageProperties;

public class PatientConsumer {

    private static final String QUEUE_NAME = "patient-queue";
    private static final String ERROR_QUEUE = "patient-queue-erreurs";

    public static void main(String[] args) throws Exception {

        // Connexion à RabbitMQ
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);
        factory.setUsername("guest");
        factory.setPassword("guest");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        // Déclarer la file (durable)
        channel.queueDeclare(QUEUE_NAME, true, false, false, null);
        channel.queueDeclare(ERROR_QUEUE, true, false, false, null);

        // Préparer les outils existants
        PatientApiClient apiClient = new PatientApiClient();
        QRCodeGenerator qrGenerator = new QRCodeGenerator();

        System.out.println("Consumer en attente de messages...");

        DeliverCallback callback = (consumerTag, delivery) -> {

            String message = new String(delivery.getBody(), "UTF-8");

            try {
                Long id = Long.parseLong(message);

                // Récupérer le patient depuis Spring Boot
                Patient patient = apiClient.getPatientById(id);

                // Créer le dossier du patient
                Path dossier = Path.of("cdn", "patient", String.valueOf(id));
                Files.createDirectories(dossier);

                // Générer le QR code
                Path qrCode = dossier.resolve("qr-code.jpeg");

                if (!Files.exists(qrCode)) {
                    qrGenerator.genererQRCode(id, qrCode.toString());
                }

                System.out.println("Traitement terminé pour le patient " + id);

                channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);

            } catch (Exception e) {
                System.err.println("Erreur de traitement : " + e.getMessage());

                try {
                    channel.basicPublish(
                            "",
                            ERROR_QUEUE,
                            MessageProperties.PERSISTENT_TEXT_PLAIN,
                            delivery.getBody()
                    );

                    channel.basicAck(
                            delivery.getEnvelope().getDeliveryTag(),
                            false
                    );

                    System.out.println("Message déplacé vers la file d'erreurs.");

                } catch (Exception erreurEnvoi) {
                    System.err.println("Impossible de déplacer le message : "
                            + erreurEnvoi.getMessage());

                    channel.basicNack(
                            delivery.getEnvelope().getDeliveryTag(),
                            false,
                            true
                    );
                }
            }
        };

        channel.basicConsume(QUEUE_NAME, false, callback, consumerTag -> {});
    }
}
