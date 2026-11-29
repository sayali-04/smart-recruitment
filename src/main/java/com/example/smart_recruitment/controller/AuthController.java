
package com.example.smart_recruitment.controller;

import com.example.smart_recruitment.dto.LoginRequestDTO;
import com.example.smart_recruitment.dto.LoginResponseDTO;
import com.example.smart_recruitment.service.AuthenticationService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationService authenticationService;

    public AuthController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    // Login API
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO loginRequest) {

        LoginResponseDTO response =
                authenticationService.login(loginRequest);

        return ResponseEntity.ok(response);
    }
}
