package com.popcornpal.request;

import com.popcornpal.entity.TheaterOwner;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NonNull;

@Data
public class TheaterRequest {
    @NonNull
    @NotBlank(message = "Name cannot be empty")
    private String name;
    @NonNull
    @NotBlank(message = "address cannot be empty")
    private String address;
    private TheaterOwner owner;
}
