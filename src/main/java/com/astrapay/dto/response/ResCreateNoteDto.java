package com.astrapay.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ResCreateNoteDto {
    private int id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
}
