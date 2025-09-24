package com.popcornpal.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShowSeatRequest {
    private Long showId;
    private Integer priceOfPremiumSeat;
    private Integer priceOfClassicSeat;
}
