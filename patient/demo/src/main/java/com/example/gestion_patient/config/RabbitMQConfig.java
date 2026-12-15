package com.example.gestion_patient.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String PATIENT_QUEUE = "patient-queue";

    @Bean
    public Queue patientQueue() {
        return new Queue(PATIENT_QUEUE, true);
    }
}