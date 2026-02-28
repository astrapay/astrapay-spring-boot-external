package com.astrapay.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ResErrorDto {
    private int status;
    private String message;
    private LocalDateTime timestamp;
}

