package com.popcornpal.controller;


import com.popcornpal.entity.Ticket;
import com.popcornpal.exception.ResourceNotFoundException;
import com.popcornpal.request.TicketRequest;
import com.popcornpal.response.TicketResponse;
import com.popcornpal.service.TicketService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    // Endpoint to book a ticket
    @PostMapping("/book")
    public TicketResponse bookTicket(@RequestBody @Valid TicketRequest ticketRequest,@RequestHeader("Authorization") String token) throws Exception {
        return ticketService.bookTicket(ticketRequest,token);
    }

    @GetMapping("/{ticketId}")
    public TicketResponse getTicketById(@PathVariable Long ticketId) throws Exception{
        return ticketService.getTicketById(ticketId);
    }

    @GetMapping("/user")
    public ResponseEntity<?> getTicketsByUserId(@RequestHeader("Authorization") String token) {
        try {
            List<TicketResponse> tickets = ticketService.getTicketsByUserId(token);

            if (tickets.isEmpty()) {
                // Return a custom message if no tickets are found
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No tickets found for user with ID: ");
            }

            // Return tickets if found
            return ResponseEntity.ok(tickets);

        } catch (ResourceNotFoundException e) {
            // Handle ResourceNotFoundException and provide a meaningful message
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        } catch (Exception e) {
            // Handle any unexpected exceptions
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while fetching tickets: " + e.getMessage());
        }
    }


     // Endpoint to cancel a ticket
     @DeleteMapping("/cancel/{ticketId}")
     public String cancelTicket(@PathVariable Long ticketId) throws Exception  {
         ticketService.cancelTicket(ticketId);
         return "Ticket canceled successfully.";
     }

}