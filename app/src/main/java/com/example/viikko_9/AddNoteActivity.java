package com.example.viikko_9;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    private EditText titleEdit;
    private EditText contentEdit;


    private Button addNoteButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        titleEdit = findViewById(R.id.TitleEdit);
        contentEdit = findViewById(R.id.ContentEdit);
        addNoteButton = findViewById(R.id.AddNoteButton);

        addNoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = titleEdit.getText().toString();
                String content = contentEdit.getText().toString();

                Note note = new Note(title, content);
                NoteStorage.getInstance().addNote(note);

                finish();
            }
        });
    }
}

