package com.example.base_spring_boot.models.dtos.res;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TokenRefreshResponse {
    private String refreshToken;
    private String accessToken;
}
