package com.popcornpal.convertor;

import com.popcornpal.entity.Show;
import com.popcornpal.entity.Ticket;
import com.popcornpal.response.TicketResponse;

public class TicketConvertor {

    public static TicketResponse returnTicket(Show show, Ticket ticket) {
        return TicketResponse.builder()
                .ticketId(ticket.getTicketId())
                .bookedSeats(ticket.getBookedSeats())
                .address(show.getTheater().getAddress())
                .theaterName(show.getTheater().getName())
                .movieName(show.getMovie().getMovieName())
                .date(show.getDate())
                .time(show.getTime())
                .totalPrice(ticket.getTotalTicketsPrice())
                .build();
    }
}
