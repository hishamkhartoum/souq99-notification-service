package com.souq99.notificationservice.service.impl;


import com.souq99.notificationservice.domain.dto.NotificationDTO;
import com.souq99.notificationservice.domain.entity.Notification;
import com.souq99.notificationservice.domain.exception.BadRequestException;
import com.souq99.notificationservice.domain.value.NotificationStatus;
import com.souq99.notificationservice.domain.value.NotificationType;
import com.souq99.notificationservice.repository.NotificationRepository;
import com.souq99.notificationservice.service.NotificationService;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.nio.charset.StandardCharsets;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Value("${twilio.sid}")
    private String twilioSID;

    @Value("${twilio.token}")
    private String twilioToken;

    @Value("${twilio.number}")
    private String twilioNumber;

    @Override
    @Async
    public void sendEmail(NotificationDTO notificationDTO) {
        log.info("Sending email to user {}", notificationDTO.getRecipientEmail());
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(
                    mimeMessage,
                    MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
                    StandardCharsets.UTF_8.name()
            );
            helper.setTo(notificationDTO.getRecipientEmail());
            helper.setSubject(notificationDTO.getSubject());
            if(notificationDTO.getTemplateName() != null){
                Context context = new Context();
                context.setVariables(notificationDTO.getTemplateVariables());
                String htmlContent = templateEngine.process(notificationDTO.getTemplateName(), context);
                helper.setText(htmlContent, true);
            }else {
                helper.setText(notificationDTO.getMessage(), true);
            }
            mailSender.send(mimeMessage);
            log.info("Email is successfully sent to user {}", notificationDTO.getRecipientEmail());
            Notification notificationToSave = Notification.builder()
                    .recipientEmail(notificationDTO.getRecipientEmail())
                    .subject(notificationDTO.getSubject())
                    .message(notificationDTO.getMessage())
                    .recipientPhone(notificationDTO.getRecipientPhone())
                    .type(NotificationType.EMAIL)
                    .status(NotificationStatus.SENT)
                    .build();
            notificationRepository.save(notificationToSave);
        }catch (Exception e){
            log.info(e.getMessage());
            Notification notificationToSave = Notification.builder()
                    .recipientEmail(notificationDTO.getRecipientEmail())
                    .subject(notificationDTO.getSubject())
                    .message(notificationDTO.getMessage())
                    .recipientPhone(notificationDTO.getRecipientPhone())
                    .type(NotificationType.EMAIL)
                    .status(NotificationStatus.FAILED)
                    .build();
            notificationRepository.save(notificationToSave);
            throw new BadRequestException("Error while sending the email out for email: "+notificationDTO.getRecipientEmail());
        }
    }

    @Override
    public void sendSMS(NotificationDTO notificationDTO) {
        log.info("Sending SMS to user {}", notificationDTO.getRecipientPhone());
        Twilio.init(twilioSID, twilioToken);

        Message.creator(new PhoneNumber(notificationDTO.getRecipientPhone()),
                new PhoneNumber(twilioNumber), notificationDTO.getMessage()+notificationDTO.getTemplateVariables().get("code")).create();
    }
}