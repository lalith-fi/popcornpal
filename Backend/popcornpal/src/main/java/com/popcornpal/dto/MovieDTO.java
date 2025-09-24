package com.popcornpal.dto;

import com.popcornpal.enums.Genre;
import com.popcornpal.enums.Language;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.sql.Date;

public class MovieDTO {

    private Long movieId;
    private String movieName;
    private Genre genre;
    private int duration; // Duration in minutes
    private Language language;
    private LocalDate releaseDate;
    private BigDecimal rating; // Rating (e.g., 1.0 to 10.0)

    // Constructor
    public MovieDTO(Long movieId, String movieName, Genre genre, int duration, Language language, LocalDate releaseDate, BigDecimal rating) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.genre = genre;
        this.duration = duration;
        this.language = language;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    // Getters and Setters
    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setTitle(String movieName) {
        this.movieName = movieName;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }
}
