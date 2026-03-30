package com.example.recyclerviewapplication;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class EventDetailActivity extends AppCompatActivity {

    TextView title;
    TextView description;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_detail);

        title = findViewById(R.id.eventTitle);
        description = findViewById(R.id.eventDescription);

        String eventTitle = getIntent().getStringExtra("title");
        String eventDescription = getIntent().getStringExtra("description");

        title.setText(eventTitle);
        description.setText(eventDescription);
    }
}