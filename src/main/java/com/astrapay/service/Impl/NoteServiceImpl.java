package com.astrapay.service.Impl;

import com.astrapay.common.response.BaseResponse;
import com.astrapay.dto.request.ReqNoteDto;
import com.astrapay.dto.response.ResCreateNoteDto;
import com.astrapay.dto.response.ResDeleteNoteDto;
import com.astrapay.dto.response.ResGetNoteDto;
import com.astrapay.entity.Note;
import com.astrapay.exception.NoteNotFoundException;
import com.astrapay.repository.NoteRepository;
import com.astrapay.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    private final AtomicInteger idCounter = new AtomicInteger(1);

    @Override
    public BaseResponse<List<ResGetNoteDto>> getAllNotes() {
        List<ResGetNoteDto> notes = noteRepository.findAll().stream()
                .map(note -> ResGetNoteDto.builder()
                        .id(note.getId())
                        .title(note.getTitle())
                        .content(note.getContent())
                        .createdAt(note.getCreatedAt())
                        .build())
                .collect(Collectors.toList());
        return new BaseResponse<>(
                true,
                "Notes retrieved successfully",
                notes
        );
    }

    @Override
    public BaseResponse<ResGetNoteDto> getNoteById(int id) {
        Note note = noteRepository.findById(id);
        if (note == null) {
            throw new NoteNotFoundException(id);
        }
        return new BaseResponse<>(
                true,
                "Note retrieved successfully",
                ResGetNoteDto.builder()
                        .id(note.getId())
                        .title(note.getTitle())
                        .content(note.getContent())
                        .createdAt(note.getCreatedAt())
                        .build()
        );
    }

    @Override
    public BaseResponse<ResCreateNoteDto> createNote(ReqNoteDto request) {
        Note note = Note.builder()
                .id(idCounter.getAndIncrement())
                .title(request.getTitle())
                .content(request.getContent())
                .createdAt(java.time.LocalDateTime.now())
                .build();

        Note saved = noteRepository.save(note);
        ResCreateNoteDto dto = ResCreateNoteDto.builder()
                .id(saved.getId())
                .title(saved.getTitle())
                .content(saved.getContent())
                .createdAt(saved.getCreatedAt())
                .build();

        return new BaseResponse<>(
                true,
                "Note created successfully",
                dto
        );
    }

    @Override
    public BaseResponse<ResDeleteNoteDto> deleteNote(int id) {
        Note note = noteRepository.findById(id);
        if (note == null) {
            throw new NoteNotFoundException(id);
        }

        boolean deleted = noteRepository.deleteById(id);
        if (!deleted) {
            throw new NoteNotFoundException(id);
        }
        ResDeleteNoteDto dto = ResDeleteNoteDto.builder()
                .id(note.getId())
                .title(note.getTitle())
                .build();
        return new BaseResponse<>(
                true,
                "Note with id " + id + " deleted successfully",
                dto
        );
    }
}
