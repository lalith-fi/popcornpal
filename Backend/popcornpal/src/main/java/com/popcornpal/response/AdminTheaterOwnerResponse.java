package com.popcornpal.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AdminTheaterOwnerResponse {

    private String userName;
    private Number theaterCount;
}
