package com.example.moviedatabase;

public class Movie {
    private String title;
    private Integer year;
    private String genre;
    private String posterResource;

    // Constructor with null and error checking [cite: 22, 23]
    public Movie(String title, Integer year, String genre, String posterResource) {
        this.title = (title != null && !title.trim().isEmpty()) ? title : "Unknown Title";
        this.year = (year != null && year > 1800) ? year : 0;
        this.genre = (genre != null && !genre.trim().isEmpty()) ? genre : "Unknown Genre";
        this.posterResource = (posterResource != null) ? posterResource : "";
    }

    public String getTitle() { return title; }
    public Integer getYear() { return year; }
    public String getGenre() { return genre; }
    public String getPosterResource() { return posterResource; }
}
