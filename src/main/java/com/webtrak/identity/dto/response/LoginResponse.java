package com.webtrak.identity.dto.response;

import java.util.List;

public record LoginResponse(
        String token,
        Long userId,
        String email,
        List<String> roles,
        String userType
) {}
