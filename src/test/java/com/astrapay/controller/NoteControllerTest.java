package com.astrapay.controller;

import com.astrapay.dto.BaseResponse;
import com.astrapay.dto.note.NoteRequestDto;
import com.astrapay.dto.note.NoteResponseDto;
import com.astrapay.enums.ErrorCode;
import com.astrapay.exception.NoteException;
import com.astrapay.service.NoteService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(NoteController.class)
@ExtendWith(MockitoExtension.class)
class NoteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private NoteService noteService;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup(WebApplicationContext context) {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void createNote_ShouldReturnCreated() throws Exception {
        NoteRequestDto requestDto = new NoteRequestDto("Sample Title", "Sample Content");
        BaseResponse<Void> response = BaseResponse.ok("Note created successfully", null);

        Mockito.when(noteService.create(any(NoteRequestDto.class))).thenReturn(response);

        mockMvc.perform(post("/api/note")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Note created successfully"));
    }

    @Test
    void getAllNotes_ShouldReturnNoteList() throws Exception {
        NoteResponseDto noteResponse = new NoteResponseDto(1L, "Sample Title", "Sample Content", LocalDateTime.now(), LocalDateTime.now());
        Page<NoteResponseDto> page = new PageImpl<>(Collections.singletonList(noteResponse), PageRequest.of(0, 10), 1);

        BaseResponse<Page<NoteResponseDto>> response = BaseResponse.ok("Success", page);

        Mockito.when(noteService.getAllNotes(any(Pageable.class))).thenReturn(response);

        mockMvc.perform(get("/api/note")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Success"))
                .andExpect(jsonPath("$.data.content[0].id").value(1))
                .andExpect(jsonPath("$.data.content[0].title").value("Sample Title"))
                .andExpect(jsonPath("$.data.content[0].content").value("Sample Content"));
    }

    @Test
    void deleteNote_ShouldReturnSuccess() throws Exception {
        BaseResponse<Void> response = BaseResponse.ok("Note deleted successfully", null);

        Mockito.when(noteService.deleteNote(eq(1L))).thenReturn(response);

        mockMvc.perform(delete("/api/note/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Note deleted successfully"));
    }

    @Test
    void createNote_ShouldReturnBadRequest_WhenRequestInvalid() throws Exception {
        NoteRequestDto invalidRequest = new NoteRequestDto("", ""); // Title kosong

        mockMvc.perform(post("/api/note")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteNote_ShouldReturnNotFound_WhenNoteDoesNotExist() throws Exception {
        Mockito.when(noteService.deleteNote(anyLong()))
                .thenThrow(new NoteException(ErrorCode.NOTE_NOT_FOUND, "Note with ID 1 not found"));

        mockMvc.perform(delete("/api/note/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Note with ID 1 not found"));
    }

    @Test
    void deleteNote_ShouldReturnDatabaseError_WhenDeleteFails() throws Exception {
        Mockito.when(noteService.deleteNote(anyLong()))
                .thenThrow(new NoteException(ErrorCode.DATABASE_ERROR, "Failed to delete note due to database issue."));

        mockMvc.perform(delete("/api/note/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Failed to delete note due to database issue."));
    }
}
