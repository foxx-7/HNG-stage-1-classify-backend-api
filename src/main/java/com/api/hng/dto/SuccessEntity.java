package com.api.hng.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SuccessEntity{
    private String status;
    private SuccessResponse data;
}
