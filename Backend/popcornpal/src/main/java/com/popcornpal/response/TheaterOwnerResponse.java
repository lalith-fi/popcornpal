package com.popcornpal.response;

import com.popcornpal.api.TheaterOwnerAPI;
import com.popcornpal.entity.Theater;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class TheaterOwnerResponse extends UserResponse implements TheaterOwnerAPI {
    private List<Theater> theaters;
}
