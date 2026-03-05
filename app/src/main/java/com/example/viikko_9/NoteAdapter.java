package com.example.viikko_9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {

    private final ArrayList<Note> notes;

    public NoteAdapter(ArrayList<Note> notes) {
        this.notes = notes;
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_note, parent, false);
        return new NoteViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        Note n = notes.get(position);
        holder.noteIdText.setText("#" + n.Id);
        holder.noteTimeAndDateText.setText(n.timeAndDate == null ? "" : n.timeAndDate);
        holder.noteTitleText.setText(n.title == null ? "" : n.title);
        holder.noteContentText.setText(n.content == null ? "" : n.content);
    }

    @Override
    public int getItemCount() {
        return notes == null ? 0 : notes.size();
    }

    static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView noteIdText, noteTimeAndDateText, noteTitleText, noteContentText;

        NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            noteIdText = itemView.findViewById(R.id.NoteIdText);
            noteTimeAndDateText = itemView.findViewById(R.id.NoteTimeAndDateText);
            noteTitleText = itemView.findViewById(R.id.NoteTitleText);
            noteContentText = itemView.findViewById(R.id.NoteContentText);
        }
    }
}

