package com.popcornpal.service;

import com.popcornpal.convertor.TicketConvertor;
import com.popcornpal.dao.ShowRepository;
import com.popcornpal.dao.TicketRepository;
import com.popcornpal.dao.UserRepository;


import com.popcornpal.entity.Show;
import com.popcornpal.entity.ShowSeat;
import com.popcornpal.entity.Ticket;
import com.popcornpal.entity.User;
import com.popcornpal.exception.ResourceNotFoundException;
import com.popcornpal.exception.SeatsNotAvailable;
import com.popcornpal.exception.ShowDoesNotExists;
import com.popcornpal.exception.TicketDoesNotExist;
import com.popcornpal.exception.UnAuthorizedException;
import com.popcornpal.exception.UserDoesNotExists;
import com.popcornpal.notification.EmailContentGenerator;
import com.popcornpal.notification.NotificationService;
import com.popcornpal.request.TicketRequest;
import com.popcornpal.response.TicketResponse;
import com.popcornpal.util.CommonUtil;
import org.springframework.data.util.Pair;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailContentGenerator emailContentGenerator;


    @Autowired
    private NotificationService notificationService;



    public TicketResponse bookTicket(TicketRequest ticketRequest, String token) throws UnAuthorizedException {
        // Retrieve Show by ID with null check
        Show show = showRepository.findById(ticketRequest.getShowId()).orElseThrow(ShowDoesNotExists::new);

        // Check for show seats list null
        if (show.getShowSeatList() == null || show.getShowSeatList().isEmpty()) {
            throw new SeatsNotAvailable();
        }

        // Extract user credentials from the token in the request
        Pair<String, String> userCreds = CommonUtil.getuserCredsFromToken(token);
        String username = userCreds.getFirst();
        // Retrieve User by username
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UserDoesNotExists();
        }

        // Check seat availability
        if (!isSeatAvailable(show.getShowSeatList(), ticketRequest.getRequestedSeatIds())) {
            throw new SeatsNotAvailable();
        }

        // Calculate total price and assign seats
        Integer totalPrice = getPriceAndAssignSeats(show.getShowSeatList(), ticketRequest.getRequestedSeatIds());
        String seats = listToString(ticketRequest.getRequestedSeatIds());

        // Create and save Ticket
        Ticket ticket = new Ticket();
        ticket.setTotalTicketsPrice(totalPrice);
        ticket.setBookedSeats(seats);
        ticket.setUser(user);
        ticket.setShow(show);
        ticket = ticketRepository.save(ticket);

        // Update User and Show with new Ticket
        user.getTicketList().add(ticket);
        show.getTicketList().add(ticket);
        userRepository.save(user);
        showRepository.save(show);

        String emailContent = emailContentGenerator.generateContent(ticket, user, show);


        try {
            // Attempt to send email notification
            notificationService.sendNotification(user.getEmail(), "Ticket Booking Confirmation", emailContent);
        } catch (Exception e) {
            // Log the error and notify the user
            System.err.println("Error sending booking email: " + e.getMessage());
            throw new RuntimeException("Booking was successful, but there was an issue sending the confirmation email. Please check your email later.");
        }

        // Use TicketConvertor to generate the response
        return TicketConvertor.returnTicket(show, ticket);
    }

    public TicketResponse getTicketById(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId);
        if (ticket == null) {
            throw new TicketDoesNotExist(); // Custom exception if ticket is not found
        }
    
        // Use TicketConvertor or build the response directly
        return TicketConvertor.returnTicket(ticket.getShow(), ticket);
    }
    
    public List<TicketResponse> getTicketsByUserId(String token) throws UnAuthorizedException {
         // Extract user credentials from the token in the request
         Pair<String, String> userCreds = CommonUtil.getuserCredsFromToken(token);
         String username = userCreds.getFirst();
         // Retrieve User by username
         User user = userRepository.findByUsername(username);
         if(user == null){
            throw new UserDoesNotExists();
         }
        List<Ticket> tickets = ticketRepository.findTicketsByUserId(user.getId());
        if (tickets.isEmpty()) {
            throw new ResourceNotFoundException("No tickets found for user with ID: " + user.getId());
        }

        return tickets.stream()
                .map(ticket -> TicketConvertor.returnTicket(ticket.getShow(), ticket))
                .collect(Collectors.toList());
    }

    /**
     * Cancel an existing ticket.
     */
    public void cancelTicket(Long ticketId) {
        // Find ticket by ID
        Ticket ticket = ticketRepository.findById(ticketId);
        if (ticket == null) {
            throw new TicketDoesNotExist();
        }

        // Retrieve the show associated with the ticket
        Show show = ticket.getShow();

        // Mark the seats as available again
        List<Long> bookedSeatIds = stringToList(ticket.getBookedSeats());
        updateSeatAvailability(show.getShowSeatList(), bookedSeatIds, true);

        // Remove the ticket from the user and show (optional)
        ticket.getUser().getTicketList().remove(ticket);

        // Delete the ticket
        ticketRepository.deleteById(ticketId);
    }

    private Boolean isSeatAvailable(List<ShowSeat> showSeatList, List<Long> requestSeats) {
        if (requestSeats == null || requestSeats.isEmpty()) {
            return false;
        }

        for (ShowSeat showSeat : showSeatList) {
            if (requestSeats.contains(showSeat.getTheaterSeat().getId()) && !showSeat.getIsAvailable()) {
                return false;
            }
        }
        return true;
    }

    private Integer getPriceAndAssignSeats(List<ShowSeat> showSeatList, List<Long> requestSeats) {
        Integer totalAmount = 0;
        for (ShowSeat showSeat : showSeatList) {
            if (requestSeats.contains(showSeat.getId().longValue())) {
                totalAmount += showSeat.getPrice();
                showSeat.setIsAvailable(false);
            }
        }
        return totalAmount;
    }

    private String listToString(List<Long> requestSeats) {
        if (requestSeats == null || requestSeats.isEmpty()) {
            return "";
        }
        return requestSeats.stream()
                        .map(String::valueOf)
                        .collect(Collectors.joining(","));
    }
    /**
     * Helper: Update seat availability.
     */
    private void updateSeatAvailability(List<ShowSeat> showSeatList, List<Long> seatIds, boolean isAvailable) {
        for (ShowSeat showSeat : showSeatList) {
            if (seatIds.contains(showSeat.getId().longValue())) {
                showSeat.setIsAvailable(isAvailable);
            }
        }
    }

    /**
     * Helper: Convert comma-separated string to List<Long>.
     */
    private List<Long> stringToList(String bookedSeats) {
        return List.of(bookedSeats.split(",")).stream()
                .map(Long::valueOf)
                .collect(Collectors.toList());
    }
}
