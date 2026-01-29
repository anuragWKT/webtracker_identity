package com.webtrak.identity.controller;

import com.webtrak.identity.dto.internal.InternalUserDto;
import com.webtrak.identity.dto.request.LoginRequest;
import com.webtrak.identity.dto.response.LoginResponse;
import com.webtrak.identity.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/validate")
    public InternalUserDto validate(
            @RequestHeader("Authorization") String authorizationHeader
    ) {
        String token = authorizationHeader.substring(7);
        return authService.validateToken(token);
    }
}
