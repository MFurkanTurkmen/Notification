package com.mft.notification.common.mapper;

import com.mft.notification.common.dto.request.UserCreateRQ;
import com.mft.notification.common.dto.response.UserRS;
import com.mft.notification.common.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS
)
public interface UserMapper {

    User toEntity(UserCreateRQ dto);

    UserRS toDto(User user);
}
