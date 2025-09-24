package com.popcornpal.convertor;

import com.popcornpal.entity.Movie;
import com.popcornpal.request.MovieRequest;
import com.popcornpal.response.MovieResponse;

public class MovieConvertor {

        public static MovieResponse movieToMovieResponse(MovieRequest movieRequest) {

           return MovieResponse.builder()
                    .movieName(movieRequest.getMovieName())
                    .duration(movieRequest.getDuration())
                    .genre(movieRequest.getGenre())
                    .language(movieRequest.getLanguage())
                    .releaseDate(movieRequest.getReleaseDate())
                    .rating(movieRequest.getRating())
                    .build();

        }



}
