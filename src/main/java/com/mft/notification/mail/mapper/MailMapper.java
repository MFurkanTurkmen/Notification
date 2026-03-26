package com.mft.notification.mail.mapper;

import com.mft.notification.mail.dto.MailHtmlRQ;
import com.mft.notification.mail.dto.MailRS;
import com.mft.notification.mail.dto.MailTextRQ;
import com.mft.notification.mail.entity.Mail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MailMapper {

    @Mapping(target = "userId", source = "user.id")
    MailRS toRS(Mail mail);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "sentAt", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "errorMessage", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Mail toEntity(MailTextRQ sendRQ);

    @Mapping(target = "body", source = "templateName")
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "sentAt", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "errorMessage", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Mail toEntity(MailHtmlRQ sendRQ);
}