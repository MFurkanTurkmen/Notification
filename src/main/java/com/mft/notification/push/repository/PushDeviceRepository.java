package com.mft.notification.push.repository;

import com.mft.notification.push.entity.PushDevice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PushDeviceRepository extends JpaRepository<PushDevice, Long> {

    List<PushDevice> findAllByUserIdAndActiveTrue(Long userId);

    Optional<PushDevice> findByDeviceToken(String deviceToken);

    boolean existsByDeviceToken(String deviceToken);

    List<PushDevice> findAllByUserId(Long userId);
}
