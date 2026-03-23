package com.example.moviedatabase;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView movieRecyclerView;
    private MovieAdapter adapter;
    private List<Movie> movies = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupRecyclerView();
        loadMovieData();
    }

    // Sets up RecyclerView [cite: 50]
    private void setupRecyclerView() {
        movieRecyclerView = findViewById(R.id.movieRecyclerView);
        movieRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MovieAdapter(movies);
        movieRecyclerView.setAdapter(adapter);
    }

    // Loads data and handles basic errors [cite: 51, 52]
    private void loadMovieData() {
        try {
            movies = JsonUtils.loadMoviesFromJson(this);
            adapter.updateMovies(movies);
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    // Shows user-friendly error messages [cite: 43]
    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}