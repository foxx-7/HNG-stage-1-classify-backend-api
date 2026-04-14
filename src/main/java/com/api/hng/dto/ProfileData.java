package com.api.hng.dto;

import lombok.Data;

@Data
public class ProfileData {
    private String name;
    private String gender;
    private long count;
    private float probability;
}
