package com.popcornpal.convertor;

import java.util.List;
import java.util.stream.Collectors;

import com.popcornpal.entity.Show;
import com.popcornpal.request.ShowRequest;
import com.popcornpal.response.ShowDetailsResponse;
import com.popcornpal.response.ShowSeatResponse;

public class ShowConvertor {

    public static Show showDtoToShow(ShowRequest showRequest) {
        Show show = Show.builder()
                .time(showRequest.getTime())
                .date(showRequest.getDate())
                .build();

        return show;
    }


    

    

    public static ShowDetailsResponse convertToShowDetailsResponse(Show show) {

        // Map the list of ShowSeat entities to ShowSeatResponse DTOs
        List<ShowSeatResponse> seatResponses = show.getShowSeatList().stream()
                .map(seat -> ShowSeatResponse.builder()
                        .id(seat.getId())
                        .seatNo(seat.getTheaterSeat().getSeatNo())
                        .seatType(seat.getTheaterSeat().getSeatType().name())
                        .price(seat.getPrice())
                        .isAvailable(seat.getIsAvailable())
                        .build())
                .collect(Collectors.toList());

        // Build the ShowDetailsResponse
        return ShowDetailsResponse.builder()
                .showId(show.getShowId())
                .movieName(show.getMovie().getMovieName())
                .theaterName(show.getTheater().getName())
                .theaterAddress(show.getTheater().getAddress())
                .showDate(show.getDate()) // Include the formatted show date
                .showTime(show.getTime()) // Include the formatted show time
                .seats(seatResponses) // Include simplified seat details
                .build();
    }
    

}
