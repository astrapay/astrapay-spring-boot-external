package com.astrapay.dto.request;

import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@Builder
public class ReqNoteDto {
    @NotBlank(message = "Title tidak boleh kosong")
    private String title;

    @NotBlank(message = "Content tidak boleh kosong")
    private String content;
}
