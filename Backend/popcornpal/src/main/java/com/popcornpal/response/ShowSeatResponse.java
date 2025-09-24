package com.popcornpal.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShowSeatResponse {
    private Integer id; // Seat ID
    private String seatNo; // Seat number (e.g., 1A)
    private String seatType; // Seat type (e.g., CLASSIC, PREMIUM)
    private Integer price; // Seat price
    private Boolean isAvailable; // Seat availability status
}
