package com.example.movie_review;

public class ReviewModel {
    private String movieName;
    private String directorName;
    private String year;
    private String reviewText;
    private float rating;

    public ReviewModel(String movieName, String directorName, String year, String reviewText, float rating) {
        this.movieName = movieName;
        this.directorName = directorName;
        this.year = year;
        this.reviewText = reviewText;
        this.rating = rating;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getDirectorName() {
        return directorName;
    }

    public String getYear() {
        return year;
    }

    public String getReviewText() {
        return reviewText;
    }

    public float getRating() {
        return rating;
    }
}
