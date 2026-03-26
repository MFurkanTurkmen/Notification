package com.mft.notification.mail.service;

import com.mft.notification.common.entity.User;
import com.mft.notification.common.repository.UserRepository;
import com.mft.notification.mail.dto.MailHtmlRQ;
import com.mft.notification.mail.dto.MailRS;
import com.mft.notification.mail.dto.MailTextRQ;
import com.mft.notification.mail.entity.Mail;
import com.mft.notification.mail.entity.enums.StatusEnum;
import com.mft.notification.mail.mapper.MailMapper;
import com.mft.notification.mail.repository.MailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MailService {

    private final MailRepository mailRepository;
    private final UserRepository userRepository;
    private final MailMapper mailMapper;
    private final MailSenderService mailSenderService;

    @Transactional
    public MailRS send(MailTextRQ request) {
        User user = null;

        if (request.userId() != null) {
            user = userRepository.findById(request.userId())
                    .orElseThrow(() -> new RuntimeException("User not found: " + request.userId()));
        }

        Mail mail = mailMapper.toEntity(request);

        if (user != null) {
            mail.setUser(user);
        }

        mail = mailRepository.save(mail);

        try {

            mailSenderService.sendText(request.toEmail(), request.subject(), request.body());

            mail.setStatus(StatusEnum.SENT);
            mail.setSentAt(LocalDateTime.now());
            mail.setErrorMessage(null);

        } catch (Exception ex) {

            mail.setStatus(StatusEnum.FAILED);
            mail.setErrorMessage(ex.getMessage());

        }

        mail = mailRepository.save(mail);
        return mailMapper.toRS(mail);
    }

    @Transactional
    public MailRS sendHtml(MailHtmlRQ request) {
        User user = null;

        if (request.userId() != null) {
            user = userRepository.findById(request.userId())
                    .orElseThrow(() -> new RuntimeException("User not found: " + request.userId()));
        }

        Mail mail = mailMapper.toEntity(request);

        if (user != null) {
            mail.setUser(user);
        }

        mail = mailRepository.save(mail);

        try {

            mailSenderService.sendHtml(request.toEmail(), request.subject(), request.templateName(),request.variables());

            mail.setStatus(StatusEnum.SENT);
            mail.setSentAt(LocalDateTime.now());
            mail.setErrorMessage(null);

        } catch (Exception ex) {

            mail.setStatus(StatusEnum.FAILED);
            mail.setErrorMessage(ex.getMessage());

        }

        mail = mailRepository.save(mail);
        return mailMapper.toRS(mail);
    }


    @Transactional(readOnly = true)
    public MailRS getById(Long id) {
        Mail mail = mailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mail not found: " + id));

        return mailMapper.toRS(mail);
    }
}