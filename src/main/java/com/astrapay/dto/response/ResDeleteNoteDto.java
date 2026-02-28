package com.astrapay.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResDeleteNoteDto {
    private int id;
    private String title;
}
