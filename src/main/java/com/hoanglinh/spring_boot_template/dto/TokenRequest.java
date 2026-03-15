package com.hoanglinh.spring_boot_template.dto;

import com.hoanglinh.spring_boot_template.constants.RegexConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request object for generating a development JWT token")
public class TokenRequest {

    @NotBlank(message = "Username is required")
    @Schema(description = "Username for the token", example = "admin")
    private String username;

    @NotBlank(message = "Email is required")
    @Pattern(regexp = RegexConstants.EMAIL_REGEX, message = "Invalid email format")
    @Schema(description = "User email for validation", example = "admin@example.com")
    private String email;

}
