package com.astrapay.repository;

import com.astrapay.entity.Note;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NoteRepositoryTest {

    private NoteRepository noteRepository;

    @BeforeEach
    void setUp() {
        noteRepository = new NoteRepository();
    }

    // ===== FindAll Tests =====

    @Test
    void testFindAll_Empty() {
        // Act
        List<Note> result = noteRepository.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(0, result.size());
    }

    @Test
    void testFindAll_WithNotes() {
        // Arrange
        Note note1 = Note.builder()
                .id(1)
                .title("Note 1")
                .content("Content 1")
                .createdAt(LocalDateTime.now())
                .build();
        Note note2 = Note.builder()
                .id(2)
                .title("Note 2")
                .content("Content 2")
                .createdAt(LocalDateTime.now())
                .build();

        noteRepository.save(note1);
        noteRepository.save(note2);

        // Act
        List<Note> result = noteRepository.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Note 1", result.get(0).getTitle());
        assertEquals("Note 2", result.get(1).getTitle());
    }

    // ===== Save Tests =====

    @Test
    void testSave_Success() {
        // Arrange
        Note note = Note.builder()
                .id(1)
                .title("Test Note")
                .content("Test Content")
                .createdAt(LocalDateTime.now())
                .build();

        // Act
        Note result = noteRepository.save(note);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("Test Note", result.getTitle());

        // Verify nota sudah tersimpan
        List<Note> allNotes = noteRepository.findAll();
        assertEquals(1, allNotes.size());
    }

    @Test
    void testSave_Multiple() {
        // Arrange
        Note note1 = Note.builder()
                .id(1)
                .title("Note 1")
                .content("Content 1")
                .createdAt(LocalDateTime.now())
                .build();
        Note note2 = Note.builder()
                .id(2)
                .title("Note 2")
                .content("Content 2")
                .createdAt(LocalDateTime.now())
                .build();

        // Act
        noteRepository.save(note1);
        noteRepository.save(note2);

        // Assert
        List<Note> allNotes = noteRepository.findAll();
        assertEquals(2, allNotes.size());
    }

    // ===== DeleteById Tests =====

    @Test
    void testDeleteById_Success() {
        // Arrange
        Note note = Note.builder()
                .id(1)
                .title("Test Note")
                .content("Test Content")
                .createdAt(LocalDateTime.now())
                .build();
        noteRepository.save(note);

        // Act
        boolean result = noteRepository.deleteById(1);

        // Assert
        assertTrue(result);
        assertEquals(0, noteRepository.findAll().size());
    }

    @Test
    void testDeleteById_NotFound() {
        // Act
        boolean result = noteRepository.deleteById(999);

        // Assert
        assertFalse(result);
        assertEquals(0, noteRepository.findAll().size());
    }

    @Test
    void testDeleteById_CorrectIdDeleted() {
        // Arrange
        Note note1 = Note.builder()
                .id(1)
                .title("Note 1")
                .content("Content 1")
                .createdAt(LocalDateTime.now())
                .build();
        Note note2 = Note.builder()
                .id(2)
                .title("Note 2")
                .content("Content 2")
                .createdAt(LocalDateTime.now())
                .build();

        noteRepository.save(note1);
        noteRepository.save(note2);

        // Act
        boolean result = noteRepository.deleteById(1);

        // Assert
        assertTrue(result);
        List<Note> allNotes = noteRepository.findAll();
        assertEquals(1, allNotes.size());
        assertEquals(2, allNotes.get(0).getId());
    }
}

