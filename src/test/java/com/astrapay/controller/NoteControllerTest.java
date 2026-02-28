package com.astrapay.controller;

import com.astrapay.common.response.BaseResponse;
import com.astrapay.dto.request.ReqNoteDto;
import com.astrapay.dto.response.ResCreateNoteDto;
import com.astrapay.dto.response.ResDeleteNoteDto;
import com.astrapay.dto.response.ResGetNoteDto;
import com.astrapay.exception.NoteNotFoundException;
import com.astrapay.service.NoteService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(NoteController.class)
class NoteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private NoteService noteService;

    @Autowired
    private ObjectMapper objectMapper;

    private ResCreateNoteDto sampleCreateNote;
    private ResDeleteNoteDto sampleDeleteNote;
    private ReqNoteDto sampleRequest;

    @BeforeEach
    void setUp() {
        // Setup sample data
        sampleCreateNote = ResCreateNoteDto.builder()
                .id(1)
                .title("Test Note")
                .content("This is a test note")
                .createdAt(LocalDateTime.now())
                .build();

        sampleDeleteNote = ResDeleteNoteDto.builder()
                .id(1)
                .title("Test Note")
                .build();

        sampleRequest = ReqNoteDto.builder()
                .title("Test Note")
                .content("This is a test note")
                .build();
    }

    // ===== GET /api/notes Tests =====

    @Test
    void testGetAllNotes_Success() throws Exception {
        // Arrange
        List<ResGetNoteDto> notes = Arrays.asList(
                ResGetNoteDto.builder()
                        .id(1)
                        .title("Note 1")
                        .content("Content 1")
                        .createdAt(LocalDateTime.now())
                        .build(),
                ResGetNoteDto.builder()
                        .id(2)
                        .title("Note 2")
                        .content("Content 2")
                        .createdAt(LocalDateTime.now())
                        .build()
        );
        BaseResponse<List<ResGetNoteDto>> response = new BaseResponse<>(true, "Success", notes);
        when(noteService.getAllNotes()).thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/api/notes")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(2)))
                .andExpect(jsonPath("$.data[0].id", is(1)))
                .andExpect(jsonPath("$.data[0].title", is("Note 1")))
                .andExpect(jsonPath("$.data[1].id", is(2)))
                .andExpect(jsonPath("$.data[1].title", is("Note 2")));

        verify(noteService, times(1)).getAllNotes();
    }

    @Test
    void testGetNoteById_Success() throws Exception {
        // Arrange
        ResGetNoteDto note = ResGetNoteDto.builder()
                .id(1)
                .title("Note 1")
                .content("Content 1")
                .createdAt(LocalDateTime.now())
                .build();
        BaseResponse<ResGetNoteDto> response = new BaseResponse<>(true, "Success", note);
        when(noteService.getNoteById(1)).thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/api/notes/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data.id", is(1)))
                .andExpect(jsonPath("$.data.title", is("Note 1")))
                .andExpect(jsonPath("$.data.content", is("Content 1")));

        verify(noteService, times(1)).getNoteById(1);
    }

    @Test
    public void testGetNoteById_NotFound() throws Exception {
        // Arrange
        doThrow(new NoteNotFoundException(999)).when(noteService).getNoteById(anyInt());

        // Act & Assert
        mockMvc.perform(get("/api/notes/999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.message", containsString("Note dengan id 999 tidak ditemukan")));

        verify(noteService, times(1)).getNoteById(999);
    }

    @Test
    void testGetAllNotes_Empty() throws Exception {
        // Arrange
        BaseResponse<List<ResGetNoteDto>> response = new BaseResponse<>(true, "Success", Collections.emptyList());
        when(noteService.getAllNotes()).thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/api/notes")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(0)));

        verify(noteService, times(1)).getAllNotes();
    }

    // ===== POST /api/notes Tests =====

    @Test
    void testCreateNote_Success() throws Exception {
        // Arrange
        BaseResponse<ResCreateNoteDto> response = new BaseResponse<>(true, "Success", sampleCreateNote);
        when(noteService.createNote(any(ReqNoteDto.class))).thenReturn(response);

        // Act & Assert
        mockMvc.perform(post("/api/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(sampleRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data.id", is(1)))
                .andExpect(jsonPath("$.data.title", is("Test Note")))
                .andExpect(jsonPath("$.data.content", is("This is a test note")));

        verify(noteService, times(1)).createNote(any(ReqNoteDto.class));
    }

    @Test
    void testCreateNote_TitleBlank() throws Exception {
        // Arrange
        ReqNoteDto invalidRequest = ReqNoteDto.builder()
                .title("")
                .content("This is a test note")
                .build();

        // Act & Assert
        mockMvc.perform(post("/api/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)))
                .andExpect(jsonPath("$.message", containsString("Title tidak boleh kosong")));

        verify(noteService, never()).createNote(any(ReqNoteDto.class));
    }

    @Test
    void testCreateNote_ContentBlank() throws Exception {
        // Arrange
        ReqNoteDto invalidRequest = ReqNoteDto.builder()
                .title("Test Note")
                .content("")
                .build();

        // Act & Assert
        mockMvc.perform(post("/api/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)))
                .andExpect(jsonPath("$.message", containsString("Content tidak boleh kosong")));

        verify(noteService, never()).createNote(any(ReqNoteDto.class));
    }


    // ===== DELETE /api/notes/{id} Tests =====

    @Test
    void testDeleteNote_Success() throws Exception {
        // Arrange
        BaseResponse<ResDeleteNoteDto> response = new BaseResponse<>(true, "Success", sampleDeleteNote);
        when(noteService.deleteNote(anyInt())).thenReturn(response);

        // Act & Assert
        mockMvc.perform(delete("/api/notes/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data.id", is(1)))
                .andExpect(jsonPath("$.data.title", is("Test Note")));

        verify(noteService, times(1)).deleteNote(1);
    }

    @Test
    void testDeleteNote_NotFound() throws Exception {
        // Arrange
        doThrow(new NoteNotFoundException(999)).when(noteService).deleteNote(anyInt());

        // Act & Assert
        mockMvc.perform(delete("/api/notes/999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.message", containsString("Note dengan id 999 tidak ditemukan")));

        verify(noteService, times(1)).deleteNote(999);
    }
}

