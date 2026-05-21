package com.souq99.notificationservice.kafka.service;

import com.souq99.notificationservice.domain.dto.NotificationDTO;
import com.souq99.notificationservice.kafka.dto.UserRegistrationEvent;
import com.souq99.notificationservice.mapper.NotificationMapper;
import com.souq99.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationConsumerListener {

    private final NotificationService notificationService;
    private final NotificationMapper notificationMapper;
    @KafkaListener(topics = "user-registration-topic",groupId = "notification-group")
    public void consumerUserRegisteredEventEmail(UserRegistrationEvent userRegistrationEvent){
        log.info("Received user registered for phone number request: "+userRegistrationEvent.getRecipientPhone());
        try{
            NotificationDTO notificationDTO = notificationMapper.fromUserRegisteredEventToEntity(userRegistrationEvent);
            notificationService.sendSMS(notificationDTO);
        }catch(Exception e){
            log.error("Error sending email out: {}",e.getMessage());
        }
    }
}
