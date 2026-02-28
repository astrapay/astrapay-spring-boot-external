package com.astrapay.controller;

import com.astrapay.common.response.BaseResponse;
import com.astrapay.dto.request.ReqNoteDto;
import com.astrapay.dto.response.ResCreateNoteDto;
import com.astrapay.dto.response.ResDeleteNoteDto;
import com.astrapay.dto.response.ResGetNoteDto;
import com.astrapay.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    @GetMapping
    public ResponseEntity<BaseResponse<List<ResGetNoteDto>>> GetAllNotes() {
        return ResponseEntity.ok(noteService.getAllNotes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<ResGetNoteDto>> getNoteById(@PathVariable int id) {
        return ResponseEntity.ok(noteService.getNoteById(id));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<ResCreateNoteDto>> createNote(@Valid @RequestBody ReqNoteDto request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(noteService.createNote(request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<BaseResponse<ResDeleteNoteDto>> deleteNote(@PathVariable int id) {
        BaseResponse<ResDeleteNoteDto> response = noteService.deleteNote(id);
        return ResponseEntity.ok(response);
    }

}
