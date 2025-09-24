package com.popcornpal.bulkMovieCreation;

import com.popcornpal.entity.Movie;
import com.popcornpal.enums.Genre;
import com.popcornpal.enums.Language;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface MovieFactory {
    default Movie createMovie(String[] movieProps){
        return Movie.builder()
                .movieName(movieProps[0])
                .genre(Genre.valueOf(movieProps[1]))
                .language(Language.valueOf(movieProps[2]))
                .duration(Integer.parseInt(movieProps[3]))
                .releaseDate(LocalDate.parse(movieProps[4]))
                .rating(BigDecimal.valueOf(Double.parseDouble(movieProps[5])))
                .build();
    }
    List<Movie> createMoviesFromDataSource();
}
