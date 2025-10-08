package com.example.labguy;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;
import java.util.concurrent.Executors;

public class addNote extends AppCompatActivity {

    Button addButton, getAddButton;
    EditText Title, textContent;
    TextView display;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_addnote);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        addButton = findViewById(R.id.button2);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent addNoteAct2 = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(addNoteAct2);
            }
        });
        getAddButton = findViewById(R.id.button3);
        Title = findViewById(R.id.editTextText);
        textContent = findViewById(R.id.editTextText2);
        display = findViewById(R.id.textView2);

        getAddButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //get Data from User (EditText)
                String strOfTitle = Title.getText().toString();
                String strOfContent = textContent.getText().toString();
                String strOfData = new Date().toString();
                //set data to TextNote class
                TextNote note1 = new TextNote();
                note1.setTitle(strOfTitle);
                note1.setTextConten(strOfContent);
                //note1.CreatedDare = strOfData;
                //show note on Textview
                display.setText(note1.getSummary());
                // OOP -> entity
                NoteEntity entity = NoteMapper.toEntity(note1);

                //add data to db
                Context context = v.getContext();
                Executors.newSingleThreadExecutor().execute(() -> {
                    AppDatabase.getInstance(context).noteDao().insert(entity);


                });
            }

        });

    }
}