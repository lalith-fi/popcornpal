package com.popcornpal.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NonNull;

@Data
public class TheaterSeatRequest {
    @NonNull
    @NotBlank
    private String address;
    @NonNull
    private Integer noOfSeatInRow;
    @NonNull
    private Integer noOfPremiumSeat;
    @NonNull
    private Integer noOfClassicSeat;
}
