package com.mft.notification.push.mapper;

import com.mft.notification.push.dto.request.PushDeviceRegisterRQ;
import com.mft.notification.push.dto.response.PushDeviceRS;
import com.mft.notification.push.entity.PushDevice;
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
public interface PushDeviceMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "lastSeenAt", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    PushDevice toEntity(PushDeviceRegisterRQ dto);

    @Mapping(target = "userId", source = "user.id")
    PushDeviceRS toRS(PushDevice entity);
}
