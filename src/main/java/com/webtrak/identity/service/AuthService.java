package com.webtrak.identity.service;

import com.webtrak.identity.dto.internal.InternalUserDto;
import com.webtrak.identity.dto.request.LoginRequest;
import com.webtrak.identity.dto.response.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    InternalUserDto validateToken(String token);
}
