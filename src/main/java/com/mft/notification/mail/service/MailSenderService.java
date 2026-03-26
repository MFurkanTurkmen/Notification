package com.mft.notification.mail.service;

import com.mft.notification.mail.util.MailTemplateLoader;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamSource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class MailSenderService {

    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String defaultFrom;

    public void sendText(String toEmail, String subject, String body) {
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, false, "UTF-8");

            helper.setFrom(defaultFrom);
            helper.setTo(toEmail);
            helper.setSubject(subject);
            helper.setText(body, false);

            javaMailSender.send(mimeMessage);
        } catch (Exception ex) {
            throw new RuntimeException("Mail send failed: " + ex.getMessage());
        }
    }

    public void sendHtml(String toEmail, String subject, String templateName, Map<String, String> variables) {

        try {

            MimeMessage mimeMessage = javaMailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, false, "UTF-8");

            String template =MailTemplateLoader.load(templateName);

            for (Map.Entry<String, String> entry : variables.entrySet()) {
                template = template.replace(
                        "{{" + entry.getKey() + "}}",
                        entry.getValue()
                );
            }

            helper.setFrom(defaultFrom);
            helper.setTo(toEmail);
            helper.setSubject(subject);
            helper.setText(template, true);

            javaMailSender.send(mimeMessage);

        } catch (Exception ex) {
            throw new RuntimeException("Mail send failed: " + ex.getMessage());
        }
    }

    public void sendTextWithCcBcc(
            String toEmail,
            String[] cc,
            String[] bcc,
            String subject,
            String body
    ) {
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, false, "UTF-8");

            helper.setFrom(defaultFrom);
            helper.setTo(toEmail);

            if (cc != null && cc.length > 0) {
                helper.setCc(cc);
            }

            if (bcc != null && bcc.length > 0) {
                helper.setBcc(bcc);
            }

            helper.setSubject(subject);
            helper.setText(body, false);

            javaMailSender.send(mimeMessage);
        } catch (Exception ex) {
            throw new RuntimeException("Mail send failed: " + ex.getMessage());
        }
    }

    public void sendHtmlWithCcBcc(
            String toEmail,
            String[] cc,
            String[] bcc,
            String subject,
            String htmlBody
    ) {
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, false, "UTF-8");

            helper.setFrom(defaultFrom);
            helper.setTo(toEmail);

            if (cc != null && cc.length > 0) {
                helper.setCc(cc);
            }

            if (bcc != null && bcc.length > 0) {
                helper.setBcc(bcc);
            }

            helper.setSubject(subject);
            helper.setText(htmlBody, true);

            javaMailSender.send(mimeMessage);
        } catch (Exception ex) {
            throw new RuntimeException("Mail send failed: " + ex.getMessage());
        }
    }

    public void sendWithAttachment(
            String toEmail,
            String subject,
            String body,
            String attachmentName,
            InputStreamSource attachmentSource,
            boolean html
    ) {
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setFrom(defaultFrom);
            helper.setTo(toEmail);
            helper.setSubject(subject);
            helper.setText(body, html);
            helper.addAttachment(attachmentName, attachmentSource);

            javaMailSender.send(mimeMessage);
        } catch (Exception ex) {
            throw new RuntimeException("Mail send failed: " + ex.getMessage());
        }
    }
}