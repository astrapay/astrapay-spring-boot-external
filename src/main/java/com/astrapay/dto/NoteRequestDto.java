package com.astrapay.dto;

import javax.validation.constraints.NotBlank;

public class NoteRequestDto {
    @NotBlank(message = "Content must not be empty")
    private String content;

    public NoteRequestDto() {}
    public NoteRequestDto(String content) { this.content = content; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}