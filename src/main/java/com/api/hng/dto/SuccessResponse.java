package com.api.hng.dto;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class SuccessResponse {
    private String name;
    private String gender;
    private float probability;
    private long sampleSize;
    private boolean isConfident;
    private LocalDateTime processedAt;
}
