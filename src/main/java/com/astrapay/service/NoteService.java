package com.astrapay.service;

import com.astrapay.configuration.mapper.NoteMapper;
import com.astrapay.dto.BaseResponse;
import com.astrapay.dto.note.NoteRequestDto;
import com.astrapay.dto.note.NoteResponseDto;
import com.astrapay.entity.Note;
import com.astrapay.enums.ErrorCode;
import com.astrapay.exception.NoteException;
import com.astrapay.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;
    private final NoteMapper noteMapper;
    public BaseResponse<Void> create(NoteRequestDto noteRequestDto) {
        log.info("Creating new note: {}", noteRequestDto);
        Note note = noteMapper.toEntity(noteRequestDto);
        noteRepository.save(note);
        return BaseResponse.ok("Note created successfully", null);
    }

    public BaseResponse<Page<NoteResponseDto>> getAllNotes(Pageable pageable) {
        log.info("Fetching all notes with pagination");
        Page<Note> notePage = noteRepository.findAll(pageable);
        Page<NoteResponseDto> responsePage = notePage.map(noteMapper::toDto);
        return BaseResponse.ok("Notes retrieved successfully", responsePage);
    }

    @Transactional
    public BaseResponse<Void> deleteNote(Long noteId) {
        Note note = noteRepository.findById(noteId)
                .orElseThrow(() -> new NoteException(ErrorCode.NOTE_NOT_FOUND, "Note with ID " + noteId + " not found"));

        try {
            noteRepository.delete(note);
            return BaseResponse.ok("Note deleted successfully", null);
        } catch (DataAccessException e) {
            throw new NoteException(ErrorCode.DATABASE_ERROR, "Failed to delete note due to database issue.");
        }
    }

}
