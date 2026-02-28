package com.astrapay.repository;

import com.astrapay.entity.Note;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class NoteRepository {
    private final List<Note> notes = new ArrayList<>();

    public List<Note> findAll() {
        return notes;
    }

    public Note findById(int id) {
        return notes.stream().filter(note -> note.getId() == id).findFirst().orElse(null);
    }

    public Note save(Note note) {
        notes.add(note);
        return note;
    }

    public boolean deleteById(int id) {
        return notes.removeIf(note -> note.getId() == id);
    }
}
