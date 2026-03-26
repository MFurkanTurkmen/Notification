package com.mft.notification.push.mapper;

import com.mft.notification.push.dto.response.PushNotificationRS;
import com.mft.notification.push.entity.PushNotification;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS
)
public interface PushNotificationMapper {

    @Mapping(target = "userId", source = "user.id")
    PushNotificationRS toRS(PushNotification entity);
}
