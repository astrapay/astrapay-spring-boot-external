package com.astrapay.entity;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Note {
    private int id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
}
