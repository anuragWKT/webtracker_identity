package com.webtrak.identity.service;

import com.webtrak.identity.entity.User;

import java.util.List;

public interface UserService {

    User loadActiveUserByEmail(String email);

    List<String> getUserRoles(User user);
}
