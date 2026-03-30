package com.example.recyclerviewapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MatchActivity extends AppCompatActivity {

    Spinner programSpinner;
    EditText hobbiesField;
    Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_match);

        programSpinner = findViewById(R.id.programSpinner);
        hobbiesField = findViewById(R.id.hobbiesField);
        submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(v -> {

            String program = programSpinner.getSelectedItem().toString();

            Intent intent = new Intent(MatchActivity.this, EventDetailActivity.class);

            if(program.equals("Science")){
                intent.putExtra("title","Science Escape Room");
                intent.putExtra("description","Description: Join us for a fun science themed escape room challenge!\n\n" +
                        "Date: April 03, 2026\n\nTime: 6:00 PM\n\nLocation: Science Building Lobby");
            }

            else if(program.equals("Engineering")){
                intent.putExtra("title","Engineer Movie Night");
                intent.putExtra("description","Description: Watch a movie with engineering students and enjoy snacks.\n\n" +
                        "Date: April 21, 2026\n\nTime: 2:00 PM\n\nLocation: Engineering Building Room 1123");
            }

            else if(program.equals("Computer Science")){
                intent.putExtra("title","Computer Science Gala");
                intent.putExtra("description","Description: A formal night event for CS students and faculty.\n\n" +
                        "Date: May 01, 2026\n\nTime: 8:00 PM\n\nLocation: Caboto Club");
            }

            else if(program.equals("Law")){
                intent.putExtra("title","Law Festival");
                intent.putExtra("description","Description: A fun festival where you get to connect with other Law students on campus.\n\n" +
                        "Date: May 11, 2026\n\nTime: 3:00 PM\n\nLocation: Law Building Basement");
            }

            startActivity(intent);
        });
    }
}