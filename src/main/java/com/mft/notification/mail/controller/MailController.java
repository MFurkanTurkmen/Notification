package com.mft.notification.mail.controller;

import com.mft.notification.mail.dto.MailHtmlRQ;
import com.mft.notification.mail.dto.MailRS;
import com.mft.notification.mail.dto.MailTextRQ;
import com.mft.notification.mail.service.MailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/mails")
@RequiredArgsConstructor
public class MailController {

    private final MailService mailService;

    @PostMapping("/send-text")
    public MailRS sendText(@RequestBody MailTextRQ request) {
        return mailService.send(request);
    }

    @PostMapping("/send-html")
    public MailRS sendHtml(@RequestBody MailHtmlRQ request) {
        return mailService.sendHtml(request);
    }

    @GetMapping("/{id}")
    public MailRS getById(@PathVariable Long id) {
        return mailService.getById(id);
    }
}