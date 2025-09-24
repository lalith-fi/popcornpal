package com.popcornpal.bulkMovieCreation;

import com.popcornpal.dao.MovieRepository;
import com.popcornpal.entity.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class MovieCSVFactory implements MovieFactory {

    private final String dataSourceLocation = "src/main/resources/movies.csv";

    @Autowired
    private MovieRepository movieRepository;

    @Override
    public List<Movie> createMoviesFromDataSource() {
        List<Movie> movies = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(dataSourceLocation))) {
            String line;
            int lineCount = 0;
            while ((line = br.readLine()) != null) {
                String[] movieData = line.split(","); // Assuming CSV is comma-separated
                if(lineCount == 0) {
                    lineCount++;
                    continue;
                }
                if (movieData.length == 6) { // Ensure there are 6 columns
                    Movie movie = createMovie(movieData);

                    // Check if the movie already exists in the database
                    if (movieRepository.findByMovieName(movie.getMovieName()) == null) {
                        movieRepository.save(movie);
                        movies.add(movie);
                    } else {
                        System.out.println("Duplicate movie found: " + movie.getMovieName());
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return movies;
    }
}
