package com.oop.week_10;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Movie> movies = JsonUtils.loadMoviesFromJson(this);
        if (movies.isEmpty()) {
            Toast.makeText(this, "Failed to load movie data", Toast.LENGTH_SHORT).show();
        } else {
            recyclerView.setAdapter(new MovieAdapter(movies));
        }
    }
}