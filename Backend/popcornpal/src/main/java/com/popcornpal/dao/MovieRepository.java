package com.popcornpal.dao;
 
import java.util.List;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.popcornpal.entity.Movie;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
 
@Repository
@Transactional
public class MovieRepository{
 
    @Autowired
    private EntityManager entityManager;
 
    // Find a movie by ID
    public Movie findById(Long id) {
        return entityManager.find(Movie.class, id);
    }
 
    // Find a movie by title
    public Movie findByMovieName(String movieName) {
        TypedQuery<Movie> query = entityManager.createQuery(
                "SELECT m FROM Movie m WHERE m.movieName = :movieName", Movie.class);
        query.setParameter("movieName", movieName);
        return query.getResultStream().findFirst().orElse(null);
    }
 
    // Save a new movie
    public Movie save(Movie movie) {
        Session currentSession = entityManager.unwrap(Session.class);
        currentSession.persist(movie);
        return movie;
    }
 
 
    // Delete a movie
    public void delete(Movie movie) {
        if (entityManager.contains(movie)) {
            entityManager.remove(movie);
        } else {
            entityManager.remove(entityManager.merge(movie));
        }
    }
 
    // Retrieve all movies
    public List<Movie> findAll() {
        TypedQuery<Movie> query = entityManager.createQuery("SELECT m FROM Movie m", Movie.class);
        return query.getResultList();
    }
 
      // Find movies by partial name (case-insensitive)
    public List<Movie> findByMovieNameContainingIgnoreCase(String movieName) {
        TypedQuery<Movie> query = entityManager.createQuery(
                "SELECT m FROM Movie m WHERE LOWER(m.movieName) LIKE LOWER(:movieName)", Movie.class);
        query.setParameter("movieName", "%" + movieName + "%");
        return query.getResultList();
    }
}
 