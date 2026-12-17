package com.bca2k26.aashutosh_listviews;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
//    ListView listView;

    ListView lv;
    String[] subjects = {"Mobile Programming", "Web Programming",
            "Desktop Programming", "TV Programming", "Watch Programming"};

    int[] images = {
            R.drawable.images,
            R.drawable.logo,
            R.drawable.logo,
            R.drawable.ic_launcher_background,
            R.drawable.ic_launcher_foreground,
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        CustomAdapterListView customAdapterListView =
                new CustomAdapterListView(MainActivity.this,subjects,images);
        lv = findViewById(R.id.my_grid_view);
        lv.setAdapter(customAdapterListView);

    }

}