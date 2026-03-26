package com.mft.notification.push.controller;

import com.mft.notification.push.dto.request.PushDeviceRegisterRQ;
import com.mft.notification.push.dto.request.PushSendToUserRQ;
import com.mft.notification.push.dto.response.PushDeviceRS;
import com.mft.notification.push.dto.response.PushNotificationRS;
import com.mft.notification.push.service.PushDeviceService;
import com.mft.notification.push.service.PushNotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/push")
@RequiredArgsConstructor
public class PushController {

    private final PushNotificationService pushNotificationService;
    private final PushDeviceService pushDeviceService;

    // ===================== CİHAZ YÖNETİMİ =====================

    @PostMapping("/devices")
    @ResponseStatus(HttpStatus.CREATED)
    public PushDeviceRS registerDevice(@Valid @RequestBody PushDeviceRegisterRQ request) {
        return pushDeviceService.register(request);
    }

    @GetMapping("/devices/{id}")
    public PushDeviceRS getDevice(@PathVariable Long id) {
        return pushDeviceService.getById(id);
    }

    @GetMapping("/devices/user/{userId}")
    public List<PushDeviceRS> getDevicesByUser(@PathVariable Long userId) {
        return pushDeviceService.getByUserId(userId);
    }

    @PatchMapping("/devices/{id}/deactivate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivateDevice(@PathVariable Long id) {
        pushDeviceService.deactivate(id);
    }

    @DeleteMapping("/devices/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDevice(@PathVariable Long id) {
        pushDeviceService.delete(id);
    }

    // ===================== BİLDİRİM GÖNDERİMİ =====================

    @PostMapping("/send/user")
    public List<PushNotificationRS> sendToUser(@Valid @RequestBody PushSendToUserRQ request) {
        return pushNotificationService.sendToUser(request);
    }

    // ===================== BİLDİRİM SORGULAMA =====================

    @GetMapping("/notifications/{id}")
    public PushNotificationRS getNotification(@PathVariable Long id) {
        return pushNotificationService.getById(id);
    }

    @GetMapping("/notifications/user/{userId}")
    public List<PushNotificationRS> getNotificationsByUser(@PathVariable Long userId) {
        return pushNotificationService.getByUserId(userId);
    }
}
