package com.souq99.notificationservice.service;

import com.souq99.notificationservice.domain.dto.NotificationDTO;

public interface NotificationService {
    void sendEmail(NotificationDTO notificationDTO);
    void sendSMS(NotificationDTO notificationDTO);
}
