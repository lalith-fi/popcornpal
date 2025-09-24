package com.popcornpal.notification;

import org.springframework.stereotype.Component;

import com.popcornpal.entity.Show;
import com.popcornpal.entity.Ticket;
import com.popcornpal.entity.User;

@Component
public class EmailContentGenerator{

    
    public String generateContent(Ticket ticket, User user, Show show) {
        return "Hello " + user.getUsername() + ",\n\n" +
               "Your ticket has been successfully booked!\n\n" +
               "Booking Details:\n" +
               "Show: " + show.getMovie().getMovieName() + "\n" +
               "Date: " + show.getDate() + "\n" +
               "Time: " + show.getTime() + "\n" +
               "Seats: " + ticket.getBookedSeats() + "\n" +
               "Total Price: $" + ticket.getTotalTicketsPrice() + "\n\n" +
               "Thank you for using PopcornPal!";
    }
}


