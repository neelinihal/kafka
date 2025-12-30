package com.ConsumerApplication.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @Value("${KAFKA_TOPIC:test-topic}")
    private String topic;

    @KafkaListener(topics = "#{__listener.topic}", groupId = "${KAFKA_GROUP_ID:my-group}")
    public void listen(String message) {
        System.out.println("Received: " + message);
        System.out.println(getTopic());
    }

    public String getTopic() {
        return topic;
    }
}
