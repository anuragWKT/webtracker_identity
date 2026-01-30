package com.webtrak.identity.service.impl;

import com.webtrak.identity.entity.User;
import com.webtrak.identity.enums.UserStatus;
import com.webtrak.identity.exception.InvalidCredentialsException;
import com.webtrak.identity.exception.UserInactiveException;
import com.webtrak.identity.repository.UserRepository;
import com.webtrak.identity.repository.UserRoleRepository;
import com.webtrak.identity.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;

    @Override
    public User loadActiveUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(InvalidCredentialsException::new);

        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new UserInactiveException();
        }

        return user;
    }

    @Override
    public List<String> getUserRoles(User user) {
        return userRoleRepository.findByUser(user)
                .stream()
                .map(ur -> ur.getRole().getName().name())
                .toList();
    }
}
