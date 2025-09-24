package com.popcornpal.controller;
import com.popcornpal.entity.Movie;
import com.popcornpal.entity.User;
import com.popcornpal.enums.Role;
import com.popcornpal.exception.UnAuthorizedException;
import com.popcornpal.request.MovieRequest;
import com.popcornpal.response.MovieResponse;
import com.popcornpal.service.MovieService;
import com.popcornpal.service.UserService;
import com.popcornpal.util.CommonUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.util.Pair;
 
import java.util.List;
 
@RestController
@RequestMapping("/movies")
public class MovieController {
 
    @Autowired
    private MovieService movieService;
 
    @Autowired
    private UserService userService;
 
    // Admin authentication check
    private void authenticateAdmin(String token) throws UnAuthorizedException {
        Pair<String, String> creds = CommonUtil.getuserCredsFromToken(token);
        var user = userService.findUser(creds.getFirst(), creds.getSecond());
        if (user == null || user.getRole() != Role.ADMIN) {
            throw new UnAuthorizedException("You are not authorized to access this resource");
        }
    }
 
    // Add a new movie (admin only)
    @PostMapping
    public ResponseEntity<Movie> addMovie(
            @RequestBody @Valid MovieRequest movieRequest,
            @RequestHeader("Authorization") String token
    ) {
        try {
            authenticateAdmin(token);
            Movie savedMovie = movieService.addMovie(movieRequest);
            return new ResponseEntity<>(savedMovie, HttpStatus.CREATED);
        } catch (UnAuthorizedException e) {
            return new ResponseEntity<>(null, HttpStatus.FORBIDDEN);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
 
    // Get all movies
    @GetMapping
    public ResponseEntity<List<MovieResponse>> getAllMovies() {
        List<MovieResponse> movies = movieService.getAllMovies();
        return new ResponseEntity<>(movies, HttpStatus.OK);
    }
 
    // Get a movie by ID
    @GetMapping("/id/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        try {
            Movie movie = movieService.getMovieById(id);
            return new ResponseEntity<>(movie, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
 
    // Get a movie by movie name
    @GetMapping("/{movieName}")
    public ResponseEntity<MovieResponse> getMovieByMovieName(@PathVariable String movieName) {
        try {
            MovieResponse movieResponse = movieService.getMovieByMovieName(movieName);
            return new ResponseEntity<>(movieResponse, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
 
    // Delete a movie by ID (admin only)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token
    ) {
        try {
            authenticateAdmin(token);
            movieService.deleteMovie(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (UnAuthorizedException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // Search movies by name (partial and case-insensitive)
    @GetMapping("/search")
    public ResponseEntity<List<MovieResponse>> searchMoviesByName(@RequestParam String query) {
        try {
            List<MovieResponse> movieResponses = movieService.searchMoviesByName(query);
            if (movieResponses.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
            return ResponseEntity.ok(movieResponses);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @GetMapping("/getAllMovies")
    public ResponseEntity<List<MovieResponse>> getAllMovies(@RequestHeader("Authorization") String token) {
        try {
            Pair<String, String> creds = CommonUtil.getuserCredsFromToken(token);
            User user = userService.findUser(creds.getFirst(), creds.getSecond());
            if(user == null){
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }
            List<MovieResponse> response = movieService.getAllMovies();
            if (response.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
 