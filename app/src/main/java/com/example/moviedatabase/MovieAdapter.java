package com.example.moviedatabase;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private List<Movie> movies;

    public MovieAdapter(List<Movie> movies) {
        this.movies = movies;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();

        // 1. Root CardView
        CardView cardView = new CardView(context);
        RecyclerView.LayoutParams cardParams = new RecyclerView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(16, 16, 16, 16);
        cardView.setLayoutParams(cardParams);
        cardView.setCardElevation(8f);
        cardView.setRadius(12f);

        // 2. Horizontal Container
        LinearLayout horizontalContainer = new LinearLayout(context);
        horizontalContainer.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        horizontalContainer.setOrientation(LinearLayout.HORIZONTAL);
        horizontalContainer.setPadding(32, 32, 32, 32);

        // 3. Poster ImageView
        ImageView posterImageView = new ImageView(context);
        LinearLayout.LayoutParams imageParams = new LinearLayout.LayoutParams(200, 300);
        posterImageView.setLayoutParams(imageParams);
        posterImageView.setBackgroundColor(Color.LTGRAY);

        // 4. Vertical Text Container
        LinearLayout textContainer = new LinearLayout(context);
        LinearLayout.LayoutParams textContainerParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        textContainerParams.setMargins(32, 0, 0, 0);
        textContainer.setLayoutParams(textContainerParams);
        textContainer.setOrientation(LinearLayout.VERTICAL);

        // 5. TextViews
        TextView titleTextView = new TextView(context);
        titleTextView.setTextSize(18f);
        titleTextView.setTextColor(Color.BLACK);
        titleTextView.setTypeface(null, android.graphics.Typeface.BOLD);

        TextView yearTextView = new TextView(context);
        yearTextView.setPadding(0, 8, 0, 0);

        TextView genreTextView = new TextView(context);
        genreTextView.setPadding(0, 8, 0, 0);

        // Assemble hierarchy
        textContainer.addView(titleTextView);
        textContainer.addView(yearTextView);
        textContainer.addView(genreTextView);

        horizontalContainer.addView(posterImageView);
        horizontalContainer.addView(textContainer);

        cardView.addView(horizontalContainer);

        return new MovieViewHolder(cardView, posterImageView, titleTextView, yearTextView, genreTextView);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        holder.bind(movies.get(position));
    }

    @Override
    public int getItemCount() {
        return movies != null ? movies.size() : 0;
    }

    public void updateMovies(List<Movie> newMovies) {
        this.movies = newMovies;
        notifyDataSetChanged();
    }

    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        private final ImageView posterImageView;
        private final TextView titleTextView;
        private final TextView yearTextView;
        private final TextView genreTextView;

        public MovieViewHolder(View itemView, ImageView poster, TextView title, TextView year, TextView genre) {
            super(itemView);
            this.posterImageView = poster;
            this.titleTextView = title;
            this.yearTextView = year;
            this.genreTextView = genre;
        }

        public void bind(Movie movie) {
            titleTextView.setText(movie.getTitle() != null ? movie.getTitle() : "Unknown");
            genreTextView.setText(movie.getGenre() != null ? movie.getGenre() : "Unknown");

            if (movie.getYear() == null || movie.getYear() == 0) {
                yearTextView.setText("Year: N/A");
            } else {
                yearTextView.setText(String.valueOf(movie.getYear()));
            }

            posterImageView.setImageResource(android.R.drawable.ic_menu_gallery);
        }
    }
}