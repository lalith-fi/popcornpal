package com.popcornpal.request;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TicketRequest {
    @NotNull(message = "Show ID cannot be null")
    private Long showId;
    @NotEmpty(message = "Requested Seat IDs cannot be empty")
    private List<Long> requestedSeatIds;
}