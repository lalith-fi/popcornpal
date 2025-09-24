package com.popcornpal.response;
 
import com.popcornpal.enums.Genre;
import com.popcornpal.enums.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
 
import java.math.BigDecimal;
import java.time.LocalDate;
 
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovieResponse {
    private Long id;
    private String movieName;
    private Genre genre;
    private Language language;
    private int duration;
    private LocalDate releaseDate;
    private BigDecimal rating;
}