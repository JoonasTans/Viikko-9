package com.example.viikko_9;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button addNoteBtn;
    private Button listNotesBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        addNoteBtn = findViewById(R.id.AddNoteActivityButton);
        listNotesBtn = findViewById(R.id.ListNotesActivityButton);

        addNoteBtn.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddNoteActivity.class);
            startActivity(i);s
        });

        listNotesBtn.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, ListNotesActivity.class);
            startActivity(i);
        });
    }
}

