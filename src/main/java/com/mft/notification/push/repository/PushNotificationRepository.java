package com.mft.notification.push.repository;

import com.mft.notification.push.entity.PushNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PushNotificationRepository extends JpaRepository<PushNotification, Long> {

    List<PushNotification> findAllByUserId(Long userId);
}
