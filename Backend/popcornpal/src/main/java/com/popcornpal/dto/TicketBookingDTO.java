package com.popcornpal.dto;

import lombok.Data;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

@Data
public class TicketBookingDTO {

    // Request-related fields
    private Long showId; // The ID of the show
    private Long userId; // The ID of the user
    private List<String> requestSeats; // The list of seat numbers the user wants to book

    // Response-related fields
    private Time time; // The time of the show
    private Date date; // The date of the show
    private String movieName; // Name of the movie
    private String theaterName; // Name of the theater
    private String address; // Address of the theater
    private String bookedSeats; // List of booked seats (comma-separated)
    private Integer totalPrice; // Total price for the booking

}
