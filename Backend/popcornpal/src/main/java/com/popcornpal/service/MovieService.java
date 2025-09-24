package com.popcornpal.service;
import java.util.Comparator;

import com.popcornpal.dao.MovieRepository;
import com.popcornpal.entity.Movie;
import com.popcornpal.exception.MovieAlreadyExistsException;
import com.popcornpal.exception.MovieNotFoundException;
import com.popcornpal.request.MovieRequest;
import com.popcornpal.response.MovieResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import java.util.List;
import java.util.stream.Collectors;
 
@Service
public class MovieService {
 
    @Autowired
    private MovieRepository movieRepository;
 
    // Add a new movie
    public Movie addMovie(MovieRequest movieRequest) {
        // Check if the movie title already exists
        if (movieRepository.findByMovieName(movieRequest.getMovieName()) != null) {
            throw new MovieAlreadyExistsException();
        }
 
        // Map DTO to entity and save
        Movie movie = new Movie();
        movie.setMovieName(movieRequest.getMovieName());
        movie.setGenre(movieRequest.getGenre());
        movie.setDuration(movieRequest.getDuration());
        movie.setLanguage(movieRequest.getLanguage());
        movie.setReleaseDate(movieRequest.getReleaseDate());
        movie.setRating(movieRequest.getRating());
        movieRepository.save(movie);
 
        return movie;
    }
 
 
    public List<MovieResponse> getAllMovies() {
        return movieRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Movie::getMovieName)) // Sort by movie name
                .map(movie -> new MovieResponse(
                        movie.getId(),
                        movie.getMovieName(),
                        movie.getGenre(),
                        movie.getLanguage(),
                        movie.getDuration(),
                        movie.getReleaseDate(),
                        movie.getRating()))
                .collect(Collectors.toList());
    }
    
 
    // Get a movie by ID
    public Movie getMovieById(Long id) {
        Movie movie = movieRepository.findById(id);
        if (movie == null) {
            throw new MovieNotFoundException();
        }
        return movie;
    }
 
    // Get a movie by movie name
    public MovieResponse getMovieByMovieName(String movieName) {
        Movie movie = movieRepository.findByMovieName(movieName);
        if (movie == null) {
            throw new MovieNotFoundException();
        }
 
        return new MovieResponse(
                movie.getId(),
                movie.getMovieName(),
                movie.getGenre(),
                movie.getLanguage(),
                movie.getDuration(),
                movie.getReleaseDate(),
                movie.getRating());
    }
 
    // Delete a movie by ID
    public void deleteMovie(Long id) {
        Movie movie = movieRepository.findById(id);
        if (movie == null) {
            throw new MovieNotFoundException();
        }
        movieRepository.delete(movie);
    }
 
    // Search movies by partial name (case-insensitive)
    public List<MovieResponse> searchMoviesByName(String query) {
        List<Movie> movies = movieRepository.findByMovieNameContainingIgnoreCase(query);
        return movies.stream()
                .map(movie -> new MovieResponse(
                        movie.getId(),
                        movie.getMovieName(),
                        movie.getGenre(),
                        movie.getLanguage(),
                        movie.getDuration(),
                        movie.getReleaseDate(),
                        movie.getRating()))
                .collect(Collectors.toList());
    }
}