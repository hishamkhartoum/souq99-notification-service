package com.souq99.notificationservice.domain.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.souq99.notificationservice.domain.value.NotificationStatus;
import com.souq99.notificationservice.domain.value.NotificationType;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDTO {


    private Long id;

    private String subject;
    private String recipientEmail;
    private String recipientPhone;
    @Column(columnDefinition = "TEXT")
    private String message;

    private NotificationType type;

    private NotificationStatus status;
    private final LocalDateTime createdAt = LocalDateTime.now();

    private String templateName;
    private Map<String, Object> templateVariables;

}
