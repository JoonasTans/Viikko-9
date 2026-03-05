package com.example.viikko_9;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class NoteStorage {
    private static final NoteStorage INSTANCE = new NoteStorage();
    private final ArrayList<Note> notes = new ArrayList<>();
    private int nextId = 1;

    private NoteStorage() {}

    public static NoteStorage getInstance() {
        return INSTANCE;
    }

    public ArrayList<Note> getNotes() {
        return notes;
    }

    public void addNote(Note note) {
        if (note == null) return;

        if (note.Id <= 0) note.Id = nextId++;

        if (note.timeAndDate == null || note.timeAndDate.trim().isEmpty()) {
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm d.M.yyyy", Locale.getDefault());
            note.timeAndDate = sdf.format(new Date());
        }

        notes.add(note);
    }
}

