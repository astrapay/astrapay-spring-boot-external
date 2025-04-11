package com.astrapay.controller;

import com.astrapay.dto.BaseResponse;
import com.astrapay.dto.note.NoteRequestDto;
import com.astrapay.dto.note.NoteResponseDto;
import com.astrapay.service.NoteService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/note")
@RequiredArgsConstructor
@Tag(name = "Note API")
public class NoteController {

    private final NoteService noteService;

    @PostMapping
    public ResponseEntity<BaseResponse<Void>> createNote(@Valid @RequestBody NoteRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(noteService.create(request));
    }

    @GetMapping
    public ResponseEntity<BaseResponse<Page<NoteResponseDto>>> getAllNotes(Pageable pageable) {
        return ResponseEntity.ok(noteService.getAllNotes(pageable));
    }

    @DeleteMapping("/{noteId}")
    public ResponseEntity<BaseResponse<Void>> deleteNote(@PathVariable Long noteId) {
        BaseResponse<Void> response = noteService.deleteNote(noteId);
        return ResponseEntity.ok(response);
    }
}
