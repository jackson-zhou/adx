package com.adx.admin.domain.auth.service;

import com.adx.admin.domain.auth.dto.RouterResponse;
import com.adx.admin.domain.auth.dto.UpdatePasswordRequest;
import com.adx.admin.domain.auth.model.UserAccount;

import java.util.List;

public interface AuthService {
    String login(String username, String password);
    UserAccount getCurrentUser(String token);
    void logout(String token);
    List<RouterResponse> getRouters(String token);
    void updatePassword(String token, UpdatePasswordRequest request);
}

