package com.mft.notification.push.service;

import com.mft.notification.common.entity.User;
import com.mft.notification.common.repository.UserRepository;
import com.mft.notification.push.dto.request.PushDeviceRegisterRQ;
import com.mft.notification.push.dto.response.PushDeviceRS;
import com.mft.notification.push.entity.PushDevice;
import com.mft.notification.push.mapper.PushDeviceMapper;
import com.mft.notification.push.repository.PushDeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PushDeviceService {

    private final PushDeviceRepository pushDeviceRepository;
    private final UserRepository userRepository;
    private final PushDeviceMapper pushDeviceMapper;

    /**
     * Yeni cihaz kaydeder veya mevcut token'ı günceller.
     */
    @Transactional
    public PushDeviceRS register(PushDeviceRegisterRQ request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new RuntimeException("User not found: " + request.userId()));

        // Token zaten varsa güncelle
        PushDevice device = pushDeviceRepository.findByDeviceToken(request.deviceToken())
                .orElse(null);

        if (device != null) {
            device.setUser(user);
            device.setPlatform(request.platform());
            device.setDeviceId(request.deviceId());
            device.setActive(true);
            device.setLastSeenAt(LocalDateTime.now());
        } else {
            device = pushDeviceMapper.toEntity(request);
            device.setUser(user);
            device.setActive(true);
            device.setLastSeenAt(LocalDateTime.now());
        }

        PushDevice saved = pushDeviceRepository.save(device);
        return pushDeviceMapper.toRS(saved);
    }

    /**
     * Cihazı pasif yapar (soft delete).
     */
    @Transactional
    public void deactivate(Long deviceId) {
        PushDevice device = pushDeviceRepository.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("Device not found: " + deviceId));
        device.setActive(false);
        pushDeviceRepository.save(device);
    }

    /**
     * Kullanıcıya ait tüm cihazları listeler.
     */
    @Transactional(readOnly = true)
    public List<PushDeviceRS> getByUserId(Long userId) {
        return pushDeviceRepository.findAllByUserId(userId)
                .stream()
                .map(pushDeviceMapper::toRS)
                .toList();
    }

    /**
     * Kullanıcıya ait aktif cihazları listeler.
     */
    @Transactional(readOnly = true)
    public List<PushDevice> getActiveDevicesByUserId(Long userId) {
        return pushDeviceRepository.findAllByUserIdAndActiveTrue(userId);
    }

    /**
     * Cihaz detayını getirir.
     */
    @Transactional(readOnly = true)
    public PushDeviceRS getById(Long id) {
        PushDevice device = pushDeviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found: " + id));
        return pushDeviceMapper.toRS(device);
    }

    /**
     * Cihazı siler.
     */
    @Transactional
    public void delete(Long id) {
        PushDevice device = pushDeviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found: " + id));
        pushDeviceRepository.delete(device);
    }
}
