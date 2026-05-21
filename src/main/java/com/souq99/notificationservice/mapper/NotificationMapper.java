package com.souq99.notificationservice.mapper;

import com.souq99.notificationservice.domain.dto.NotificationDTO;
import com.souq99.notificationservice.kafka.dto.UserRegistrationEvent;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {
    
    public NotificationDTO fromUserRegisteredEventToEntity(UserRegistrationEvent userRegistrationEvent) {
        if (userRegistrationEvent == null) {
            return null;
        }

        return NotificationDTO.builder()
                .id(userRegistrationEvent.getId())
                .recipientPhone(userRegistrationEvent.getRecipientPhone())
                .message(userRegistrationEvent.getMessage())
                .templateVariables(userRegistrationEvent.getTemplateVariables())
                .build();
    }
}
