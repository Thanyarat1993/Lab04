package com.example.labguy;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button addButton;
    Button browesButton;
    Button aboutmeButton;
    ProgressBar ProgressBar;
    ImageView logo;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        addButton = findViewById(R.id.button);
        logo = findViewById(R.id.imageView);
       // logo.setImageResource(R.drawable.);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent AddNoteAct = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(AddNoteAct);
            }

        });
        browesButton =findViewById(R.id.button4);
        ProgressBar =findViewById(R.id.progressBar1);
        ProgressBar.setVisibility(View.GONE);
        //load data form DB
        browesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //1Show progress bar
                ProgressBar.setVisibility(View.VISIBLE);
                //2create thread
                new Thread(() -> {

                    //2.1 delay 2 seconds
                   try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    //2.2load data from BD

                    //2.3back to main thread
                    runOnUiThread(()->{
                        ProgressBar.setVisibility(View.GONE);
                        //2.4go to Browse
                        Intent browseNoteAct = new Intent(getApplicationContext(),BrowseNote.class);
                        startActivity(browseNoteAct);
                        finish();
                    });
                    //2.4go to Browse

                }).start();
                //go to Browse Note Acitvity
            }
        });
       //aboutmeButton= findViewById(R.id.button5);
        //aboutmeButton.setOnClickListener(new View.OnClickListener() {
         //   @Override
          //  public void onClick(View v) {

          //  }
       // });
    }
}