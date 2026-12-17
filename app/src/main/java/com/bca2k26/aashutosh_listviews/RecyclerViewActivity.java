package com.bca2k26.aashutosh_listviews;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class RecyclerViewActivity extends AppCompatActivity {
    String[] subjects = {"Mobile Programming", "Web Programming",
            "Desktop Programming", "TV Programming", "Watch Programming"};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);


        RecyclerView recyclerView = findViewById(R.id.rcv);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RecyclerViewCustomAdapter recyclerViewCustomAdapter = new RecyclerViewCustomAdapter(subjects);
        recyclerView.setAdapter(recyclerViewCustomAdapter);



    }
}