package com.mft.notification.mail.util;

import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class MailTemplateLoader {

    public static String load(String templateName) {

        try {
            ClassPathResource resource =
                    new ClassPathResource("mail/templates/" + templateName);

            byte[] bytes = resource.getInputStream().readAllBytes();

            return new String(bytes, StandardCharsets.UTF_8);

        } catch (IOException e) {
            throw new RuntimeException("Template not found: " + templateName);
        }
    }
}
