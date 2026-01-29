package com.webtrak.identity.service.impl;

import com.webtrak.identity.dto.internal.InternalUserDto;
import com.webtrak.identity.dto.request.LoginRequest;
import com.webtrak.identity.dto.response.LoginResponse;
import com.webtrak.identity.entity.User;
import com.webtrak.identity.exception.InvalidCredentialsException;
import com.webtrak.identity.mapper.UserMapper;
import com.webtrak.identity.security.jwt.JwtUtil;
import com.webtrak.identity.service.AuthService;
import com.webtrak.identity.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userService.loadActiveUserByEmail(request.email());

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new InvalidCredentialsException();

        }

        List<String> roles = userService.getUserRoles(user);

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getId(),
                roles,
                user.getUserType().name()
        );

        return new LoginResponse(
                token,
                user.getId(),
                user.getEmail(),
                roles,
                user.getUserType().name()
        );
    }

    @Override
    public InternalUserDto validateToken(String token) {

        var claims = jwtUtil.validateToken(token);

        String email = claims.getSubject();

        User user = userService.loadActiveUserByEmail(email);
        List<String> roles = userService.getUserRoles(user);

        return UserMapper.toInternalDto(user, roles);
    }
}
