package com.webtrak.identity.dto.internal;

import java.util.List;

public record InternalUserDto(
        Long userId,
        String email,
        String userType,
        List<String> roles,
        boolean active
) {}
