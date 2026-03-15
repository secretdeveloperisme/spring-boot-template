package com.hoanglinh.spring_boot_template.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response object containing the generated JWT token")
public class TokenResponse {

    @Schema(description = "The JWT access token")
    private String token;
}
