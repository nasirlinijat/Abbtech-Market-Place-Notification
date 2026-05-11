package com.abbtech.notification.consumer;

import com.abbtech.notification.dto.RequestNotificationDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {


    @KafkaListener(topics = "payments.events.success", groupId = "payments-group")
    public void consumeNotification(RequestNotificationDto request, Acknowledgment acknowledgment) {
        System.out.println(request);
        acknowledgment.acknowledge();
    }
}
