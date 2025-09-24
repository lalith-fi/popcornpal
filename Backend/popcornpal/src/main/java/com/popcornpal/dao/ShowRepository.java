package com.popcornpal.dao;

import com.popcornpal.entity.Show;
import com.popcornpal.response.TheaterOccupancyResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {
    // You can define custom queries here if needed
    @Query("SELECT s FROM Show s WHERE s.movie.id = :movieId")
    List<Show> findShowsByMovieId(@Param("movieId") Long movieId);

    Show findByTimeAndDateAndMovieId(Time time, Date date, Long movieId);

    @Query("SELECT new com.popcornpal.response.TheaterOccupancyResponse(t.name, " +
            "ROUND(SUM(CASE WHEN ss.isAvailable = false THEN 1 ELSE 0 END) * 100.0 / COUNT(ss.id), 2)) " +
            "FROM Theater t " +
            "JOIN t.showList s " +
            "JOIN s.showSeatList ss " +  // Join with ShowSeat
            "WHERE t.owner.id = :ownerId " +
            "GROUP BY t.name")
    List<TheaterOccupancyResponse> calculateTheaterOccupancyForOwner(@Param("ownerId") Long ownerId);


}