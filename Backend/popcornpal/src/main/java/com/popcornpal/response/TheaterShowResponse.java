package com.popcornpal.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class TheaterShowResponse {
    private String name; // Theater name
    private String address; // Theater address
    private List<ShowResponse> shows;
}
