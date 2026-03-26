package com.mft.notification.push.service;

import com.google.firebase.messaging.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class FirebasePushSenderService {

    private final FirebaseMessaging firebaseMessaging;

    /**
     * Tek bir cihaza bildirim gönderir.
     */
    public String sendToDevice(String deviceToken, String title, String body, String imageUrl) {
        try {
            Notification.Builder notificationBuilder = Notification.builder()
                    .setTitle(title)
                    .setBody(body);

            if (imageUrl != null && !imageUrl.isBlank()) {
                notificationBuilder.setImage(imageUrl);
            }

            Message message = Message.builder()
                    .setToken(deviceToken)
                    .setNotification(notificationBuilder.build())
                    .build();

            String response = firebaseMessaging.send(message);
            log.info("Push notification sent to device. Token: {}, Response: {}", deviceToken, response);
            return response;

        } catch (FirebaseMessagingException e) {
            log.error("Push notification failed for token: {}. Error: {}", deviceToken, e.getMessage());
            throw new RuntimeException("Push notification failed: " + e.getMessage(), e);
        }
    }
}
