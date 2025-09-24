package com.popcornpal.convertor;

import com.popcornpal.dao.TheaterOwnerRepository;
import com.popcornpal.entity.TheaterOwner;
import com.popcornpal.entity.User;
import com.popcornpal.enums.Role;
import com.popcornpal.request.TheaterOwnerRequest;
import com.popcornpal.request.UserRequest;
import com.popcornpal.response.TheaterOwnerResponse;

public class TheaterOwnerConvertor {
    public static TheaterOwner theaterOwnerDtoToTheaterOwner(TheaterOwnerRequest ownerRequest) {
        TheaterOwner owner = TheaterOwner.builder().
                username(ownerRequest.getUsername()).
                password(ownerRequest.getPassword()).
                role(ownerRequest.getRole()).
                build();
        return owner;
    }
    public static TheaterOwnerResponse theaterOwnerToTheaterOwnerResponse(TheaterOwner owner) {
        TheaterOwnerResponse response = TheaterOwnerResponse.builder().
                username(owner.getUsername()).
                role(owner.getRole()).
                theaters(owner.getTheaters()).
                build();
        return response;
    }
}
