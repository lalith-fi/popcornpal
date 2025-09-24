package com.popcornpal.syncronization;

import com.popcornpal.bulkMovieCreation.MovieCSVFactory;
import com.popcornpal.bulkMovieCreation.MovieFactory;
import com.popcornpal.entity.Movie;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component

public class MovieSyncHandler {
    private static List<MovieFactory> MOVIE_FACTORIES = new ArrayList<>();

    public MovieSyncHandler(MovieFactory ... movieFactories) {
        MOVIE_FACTORIES.addAll(Arrays.asList(movieFactories));
    }
    public static void syncMovies() {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        try {
            for (MovieFactory factory : MOVIE_FACTORIES) {
                executorService.submit(() -> {
                    List<Movie> movies = factory.createMoviesFromDataSource();
                    System.out.println("Movies created by " + factory.getClass().getSimpleName() + ": " );
                    movies.forEach(System.out::println);
                });
            }
        } finally {
            // Ensure the thread pool is shut down properly
            executorService.shutdown();
        }
    }
}
