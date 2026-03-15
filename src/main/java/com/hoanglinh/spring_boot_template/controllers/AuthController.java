package com.hoanglinh.spring_boot_template.controllers;

import com.hoanglinh.spring_boot_template.configurations.JwtService;
import com.hoanglinh.spring_boot_template.dto.ApiResponse;
import com.hoanglinh.spring_boot_template.dto.TokenRequest;
import com.hoanglinh.spring_boot_template.dto.TokenResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication Controller", description = "Endpoints for generating authentication tokens (Development Only)")
public class AuthController {

    private final JwtService jwtService;

    @Operation(summary = "Generate a JWT token", description = "Generates a JWT token for the provided username. Useful for development and testing.")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Token generated successfully")
    @PostMapping("/token")
    public ResponseEntity<ApiResponse<TokenResponse>> generateToken(@Valid @RequestBody TokenRequest request) {
        
        // Mock UserDetails for generating the token
        UserDetails userDetails = new User(request.getUsername(), "", new ArrayList<>());
        
        String jwtToken = jwtService.generateToken(userDetails);
        
        TokenResponse response = TokenResponse.builder()
                .token(jwtToken)
                .build();
                
        return ResponseEntity.ok(ApiResponse.success(response, "Token generated successfully"));
    }
}
