package com.credo.platform.auth.service;

import com.credo.platform.auth.dto.LoginRequest;
import com.credo.platform.auth.dto.LoginResponse;
import com.credo.platform.auth.entity.CredoAdmin;
import com.credo.platform.auth.security.JwtTokenProvider;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final CredoAdminService adminService;
    private final JwtTokenProvider tokenProvider;

    public AuthenticationService(
            CredoAdminService adminService,
            JwtTokenProvider tokenProvider
    ) {
        this.adminService = adminService;
        this.tokenProvider = tokenProvider;
    }

    public LoginResponse login(LoginRequest request) {

        CredoAdmin admin = adminService.loadByEmail(request.getEmail());

        if (!admin.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = tokenProvider.generateToken(
                admin.getEmail(),
                "CREDO_SUPER_ADMIN"
        );

        return new LoginResponse(token, "CREDO_SUPER_ADMIN");
    }
}
