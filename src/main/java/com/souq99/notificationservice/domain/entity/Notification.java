package com.souq99.notificationservice.domain.entity;



import com.souq99.notificationservice.domain.value.NotificationStatus;
import com.souq99.notificationservice.domain.value.NotificationType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "notifications")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;
    private String recipientEmail;
    private String recipientPhone;
    private String message;

    @Enumerated(EnumType.STRING)
    private NotificationType type;

    @Enumerated(EnumType.STRING)
    private NotificationStatus status;
    private final LocalDateTime createdAt = LocalDateTime.now();
}










