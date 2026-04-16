package com.api.hng.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class SuccessResponse {
    private String name;
    private String gender;
    private float probability;
    private int sample_size;

    @JsonProperty("is_confident")
    private boolean is_confident;
    private Instant processed_at;
}
