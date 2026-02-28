package com.astrapay.service;

import com.astrapay.common.response.BaseResponse;
import com.astrapay.dto.request.ReqNoteDto;
import com.astrapay.dto.response.ResCreateNoteDto;
import com.astrapay.dto.response.ResGetNoteDto;
import com.astrapay.entity.Note;
import com.astrapay.exception.NoteNotFoundException;
import com.astrapay.repository.NoteRepository;
import com.astrapay.service.Impl.NoteServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NoteServiceTest {

    @Mock
    private NoteRepository noteRepository;

    @InjectMocks
    private NoteServiceImpl noteService;

    private Note sampleNote;
    private ReqNoteDto sampleRequest;

    @BeforeEach
    void setUp() {
        // Setup sample data
        sampleNote = Note.builder()
                .id(1)
                .title("Test Note")
                .content("This is a test note")
                .createdAt(LocalDateTime.now())
                .build();

        sampleRequest = ReqNoteDto.builder()
                .title("Test Note")
                .content("This is a test note")
                .build();
    }

    // ===== GetAllNotes Tests =====

    @Test
    void testGetAllNotes_Success() {
        // Arrange
        List<Note> notes = new ArrayList<>();
        notes.add(sampleNote);
        when(noteRepository.findAll()).thenReturn(notes);

        // Act
        List<ResGetNoteDto> result = noteService.getAllNotes().getData();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1, result.get(0).getId());
        assertEquals("Test Note", result.get(0).getTitle());

        verify(noteRepository, times(1)).findAll();
    }

    @Test
    void testGetAllNotes_Empty() {
        // Arrange
        when(noteRepository.findAll()).thenReturn(new ArrayList<>());

        // Act
        List<ResGetNoteDto> result = noteService.getAllNotes().getData();

        // Assert
        assertNotNull(result);
        assertEquals(0, result.size());

        verify(noteRepository, times(1)).findAll();
    }

    // ===== CreateNote Tests =====

    @Test
    void testCreateNote_Success() {
        // Arrange
        when(noteRepository.save(any(Note.class))).thenReturn(sampleNote);

        // Act
        BaseResponse<ResCreateNoteDto> result = noteService.createNote(sampleRequest);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getData().getId());
        assertEquals("Test Note", result.getData().getTitle());
        assertEquals("This is a test note", result.getData().getContent());

        verify(noteRepository, times(1)).save(any(Note.class));
    }

    @Test
    void testCreateNote_ValidateTitle() {
        // Arrange
        ReqNoteDto request = ReqNoteDto.builder()
                .title("Valid Title")
                .content("Valid content for testing")
                .build();
        when(noteRepository.save(any(Note.class))).thenReturn(sampleNote);

        // Act
        BaseResponse<ResCreateNoteDto> result = noteService.createNote(request);

        // Assert
        assertNotNull(result);
        assertEquals("Test Note", result.getData().getTitle());

        verify(noteRepository, times(1)).save(any(Note.class));
    }

    // ===== DeleteNote Tests =====

    @Test
    void testDeleteNote_Success() {
        // Arrange
        when(noteRepository.deleteById(anyInt())).thenReturn(Boolean.valueOf(true));

        // Act
        assertDoesNotThrow(() -> noteService.deleteNote(1));

        // Assert
        verify(noteRepository, times(1)).deleteById(1);
    }

    @Test
    void testDeleteNote_NotFound() {
        // Arrange
        when(noteRepository.deleteById(anyInt())).thenReturn(Boolean.valueOf(false));

        // Act & Assert
        assertThrows(NoteNotFoundException.class, () -> noteService.deleteNote(999));

        verify(noteRepository, times(1)).deleteById(999);
    }

    @Test
    void testDeleteNote_CheckExceptionMessage() {
        // Arrange
        when(noteRepository.deleteById(anyInt())).thenReturn(Boolean.valueOf(false));

        // Act & Assert
        NoteNotFoundException exception = assertThrows(NoteNotFoundException.class,
                () -> noteService.deleteNote(123));

        assertTrue(exception.getMessage().contains("123"));
        assertTrue(exception.getMessage().contains("tidak ditemukan"));
    }
}

