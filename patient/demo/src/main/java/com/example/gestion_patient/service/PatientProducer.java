package com.example.gestion_patient.service;

import com.example.gestion_patient.config.RabbitMQConfig;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class PatientProducer {

    private final RabbitTemplate rabbitTemplate;

    public PatientProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void envoyerPatient(Long idPatient) {

        rabbitTemplate.convertAndSend(
            RabbitMQConfig.PATIENT_QUEUE,
            String.valueOf(idPatient)
        );

        System.out.println("Patient envoyé dans RabbitMQ : " + idPatient);
    }
}