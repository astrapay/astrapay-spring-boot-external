package com.astrapay.dto.note;

import lombok.*;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NoteRequestDto {

    @NotBlank(message = "Title must not be empty")
    private String title;

    @NotBlank(message = "Content must not be empty")
    private String content;
}
