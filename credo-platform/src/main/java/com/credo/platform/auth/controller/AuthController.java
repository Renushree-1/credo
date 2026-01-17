package com.credo.platform.auth.controller;

import com.credo.platform.auth.dto.LoginRequest;
import com.credo.platform.auth.dto.LoginResponse;
import com.credo.platform.auth.service.AuthenticationService;
import com.credo.platform.common.utils.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationService authService;

    public AuthController(AuthenticationService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(
            @RequestBody LoginRequest request
    ) {
        return ApiResponse.success(authService.login(request));
    }
}
