package com.webtrak.identity.repository;

import com.webtrak.identity.entity.User;
import com.webtrak.identity.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {

    List<UserRole> findByUser(User user);
}
