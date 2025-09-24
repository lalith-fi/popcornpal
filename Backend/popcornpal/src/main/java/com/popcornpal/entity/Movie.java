
package com.popcornpal.entity;

import com.popcornpal.enums.Genre;
import com.popcornpal.enums.Language;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Movies", uniqueConstraints = @UniqueConstraint(columnNames = {"movieName"}))
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    @NotNull(message = "Movie name must not be null.")
    @Size(min = 1, max = 255, message = "Movie name must be between 1 and 255 characters.")
    private String movieName;

    @Enumerated(value = EnumType.STRING)
    @NotNull(message = "Genre must not be null.")
    private Genre genre;

    @Enumerated(value = EnumType.STRING)
    @NotNull(message = "Language must not be null.")
    private Language language;

    @Column(nullable = false)
    @Min(value = 1, message = "Duration must be at least 1 minute.")
    @Max(value = 500, message = "Duration must not exceed 500 minutes.") // Assuming 500 as a reasonable upper limit
    private int duration; // Duration in minutes

    @Column(name = "release_date", nullable = false)
    @NotNull(message = "Release date must not be null.")
    private LocalDate releaseDate;

    @Column(nullable = false, precision = 2, scale = 1)
    @NotNull(message = "Rating must not be null.")
    private BigDecimal rating;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Show> shows = new ArrayList<>();

//    // Getters and Setters
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getMovieName() {
//        return movieName;
//    }
//
//    public void setMovieName(String movieName) {
//        this.movieName = movieName;
//    }
//
//    public Genre getGenre() {
//        return genre;
//    }
//
//    public void setGenre(Genre genre) {
//        this.genre = genre;
//    }
//
//    public Language getLanguage() {
//        return language;
//    }
//
//    public void setLanguage(Language language) {
//        this.language = language;
//    }
//
//    public int getDuration() {
//        return duration;
//    }
//
//    public void setDuration(int duration) {
//        this.duration = duration;
//    }
//
//    public LocalDate getReleaseDate() {
//        return releaseDate;
//    }
//
//    public void setReleaseDate(LocalDate releaseDate) {
//        this.releaseDate = releaseDate;
//    }
//
//    public BigDecimal getRating() {
//        return rating;
//    }
//
//    public void setRating(BigDecimal rating) {
//        this.rating = rating;
//    }
//
//    public List<Show> getShows() {
//        return shows;
//    }
//
//    public void setShows(List<Show> shows) {
//        this.shows = shows;
//    }
}
