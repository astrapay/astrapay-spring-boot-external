package com.astrapay.service;

import com.astrapay.dto.NoteDto;
import com.astrapay.dto.NoteRequestDto;
import com.astrapay.entity.Note;
import com.astrapay.exception.NoteNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class NoteService {

    private final Map<Long, Note> notes = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<NoteDto> getAllNotes() {
        return notes.values().stream()
                .map(n -> new NoteDto(n.getId(), n.getContent()))
                .collect(Collectors.toList());
    }

    public NoteDto addNote(NoteRequestDto request) {
        Long id = counter.getAndIncrement();
        Note note = new Note(id, request.getContent());
        notes.put(id, note);
        return new NoteDto(note.getId(), note.getContent());
    }

    public void deleteNote(Long id) {
        Note removed = notes.remove(id);
        if (removed == null) {
            throw new NoteNotFoundException(id);
        }
    }
}