package com.popcornpal.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShowDetailsResponse {
    private Long showId;                 // Show ID
    private String movieName;            // Movie name
    private String theaterName;          // Theater name
    private String theaterAddress;       // Theater address
    private Date showDate;             // Show date (e.g., "2024-11-29")
    private Time showTime;             // Show time (e.g., "18:30")
    private List<ShowSeatResponse> seats; // List of seat details
}
