package com.popcornpal.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Date;

@Entity
@Table(name = "TICKETS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;

    @NotNull(message = "Total ticket price cannot be null")
    @Positive(message = "Total ticket price must be greater than zero")
    private Integer totalTicketsPrice;

    @NotEmpty(message = "Booked seats cannot be empty")
    private String bookedSeats;

   
    @ManyToOne
    @JoinColumn(name = "show_show_id", nullable = false)
    private Show show;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    @NotNull( message = "User cannot be null")
    private User user;

    @CreationTimestamp
    private Date bookedAt;



}
