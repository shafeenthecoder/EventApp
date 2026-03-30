package com.example.recyclerviewapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import android.content.Intent;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    CardAdapter adapter;
    ArrayList<CardItem> cardList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);


        cardList = new ArrayList<>();
        cardList.add(new CardItem(
                "Science Escape Room",
                "Description: Join us for a fun science themed escape room challenge!\n\n" +
                        "Date: April 03, 2026\n\nTime: 6:00 PM\n\nLocation: Science Building Lobby"
        ));

        cardList.add(new CardItem(
                "Engineer Movie Night",
                "Description: Watch a movie with engineering students and enjoy snacks.\n\n" +
                        "Date: April 21, 2026\n\nTime: 2:00 PM\n\nLocation: Engineering Building Room 1123"
        ));

        cardList.add(new CardItem(
                "Computer Science Gala",
                "Description: A formal night event for CS students and faculty.\n\n" +
                        "Date: May 01, 2026\n\nTime: 8:00 PM\n\nLocation: Caboto Club"
        ));

        cardList.add(new CardItem(
                "Law Festival",
                "Description: A fun festival where you get to connect with other Law students on campus.\n\n" +
                        "Date: May 11, 2026\n\nTime: 3:00 PM\n\nLocation: Law Building Basement"
        ));


        adapter = new CardAdapter(cardList);
        recyclerView.setAdapter(adapter);


        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Button matchButton = findViewById(R.id.matchButton);

        matchButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MatchActivity.class);
            startActivity(intent);
        });
    }
}