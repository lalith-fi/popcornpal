package com.popcornpal.request;

import com.popcornpal.enums.Genre;
import com.popcornpal.enums.Language;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class MovieRequest {
    private Long id;
    private String movieName;
    private Genre genre;
    private Language language;
    private int duration;
    private LocalDate releaseDate;
    private BigDecimal rating;
}
