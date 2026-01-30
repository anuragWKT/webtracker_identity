package com.webtrak.identity.mapper;

import com.webtrak.identity.dto.internal.InternalUserDto;
import com.webtrak.identity.entity.User;

import java.util.List;

public class UserMapper {

    private UserMapper() {}

    public static InternalUserDto toInternalDto(
            User user,
            List<String> roles
    ) {
        return new InternalUserDto(
                user.getId(),
                user.getEmail(),
                user.getUserType().name(),
                roles,
                user.getStatus().name().equals("ACTIVE")
        );
    }
}
