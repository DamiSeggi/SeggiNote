package com.example.note.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.note.dto.NoteDTO;
import com.example.note.model.Note;
import com.example.note.repository.NoteRepo;

import jakarta.persistence.EntityNotFoundException;

@Service
public class NoteService {
    private final NoteRepo repo;

    public NoteService(NoteRepo repo) {
        this.repo = repo;
    }

    public List<Note> getAllNotes() {
        return repo.findAll();
    }

    public Note getNote(int id) {
        return repo.findById(id).orElseThrow(() -> 
            new EntityNotFoundException("Note with ID " + id + " not found"));
    }

    public String createNote(NoteDTO dto) {
        Note note = new Note(dto.title(), dto.content(), dto.tag(), dto.pin(), LocalDateTime.now());
        repo.save(note);
        return "Saved Note with ID: " + note.getNoteId();
    }

    public String updateNote(NoteDTO dto, int id) {
        Note note = repo.findById(id).orElseThrow(() -> 
            new EntityNotFoundException("Note with ID " + id + " not found"));
        note.setTitle(dto.title());
        note.setContent(dto.content());
        note.setTag(dto.tag());
        note.setPin(dto.pin());
        note.setDate(LocalDateTime.now());
        repo.save(note);
        return "Updated Note with ID: " + id;
    }

    public String deleteNote(int id) {
        Note note = repo.findById(id).orElseThrow(() -> 
            new EntityNotFoundException("Note with ID " + id + " not found"));
        repo.delete(note);
        return "Deleted Note with ID: " + id;
    }

    public String managePin(int id) {
        Note note = repo.findById(id).orElseThrow(() -> 
            new EntityNotFoundException("Note with ID " + id + " not found"));

        note.setPin(!note.getPin());
        repo.save(note);
        return (note.getPin() ? "pinned" : "un-pinned") + " note with ID: " + note.getNoteId();
    }
}
