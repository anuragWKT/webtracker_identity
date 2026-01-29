package com.webtrak.identity.config;

import com.webtrak.identity.entity.Role;
import com.webtrak.identity.entity.User;
import com.webtrak.identity.entity.UserRole;
import com.webtrak.identity.enums.RoleType;
import com.webtrak.identity.enums.UserStatus;
import com.webtrak.identity.enums.UserType;
import com.webtrak.identity.repository.RoleRepository;
import com.webtrak.identity.repository.UserRepository;
import com.webtrak.identity.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initData(
            RoleRepository roleRepository,
            UserRepository userRepository,
            UserRoleRepository userRoleRepository
    ) {
        return args -> {

            // 1. Roles
            for (RoleType roleType : RoleType.values()) {
                roleRepository.findByName(roleType)
                        .orElseGet(() -> roleRepository.save(
                                Role.builder().name(roleType).build()
                        ));
            }

            // 2. Admin user
            userRepository.findByEmail("admin@webtrak.com")
                    .orElseGet(() -> {
                        User admin = User.builder()
                                .email("admin@webtrak.com")
                                .employeeId("EMP-ADMIN")
                                .passwordHash(passwordEncoder.encode("admin123"))
                                .userType(UserType.EMPLOYEE)
                                .status(UserStatus.ACTIVE)
                                .accountLocked(false)
                                .credentialsExpired(false)
                                .build();

                        userRepository.save(admin);

                        Role adminRole = roleRepository.findByName(RoleType.ADMIN).orElseThrow();

                        userRoleRepository.save(
                                UserRole.builder()
                                        .user(admin)
                                        .role(adminRole)
                                        .build()
                        );

                        return admin;
                    });
        };
    }
}
