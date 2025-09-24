package com.popcornpal.convertor;


import com.popcornpal.entity.Theater;
import com.popcornpal.request.TheaterRequest;
import com.popcornpal.response.TheaterResponse;

public class TheaterConvertor {

    public static Theater theaterDtoToTheater(TheaterRequest theaterRequest) {
        Theater theater = Theater.builder()
                .name(theaterRequest.getName())
                .address(theaterRequest.getAddress())
                .owner(theaterRequest.getOwner())
                .build();
        return theater;
    }

    public static TheaterResponse theaterToTheaterResponse(Theater theater) {
        TheaterResponse theaterResponse = TheaterResponse.builder()
                .id(theater.getId())
                .name(theater.getName())
                .address(theater.getAddress())
                .build();
        return theaterResponse;
    }
}
