package com.popcornpal.convertor;

import com.popcornpal.entity.User;
import com.popcornpal.request.UserRequest;
import com.popcornpal.response.UserResponse;

public class UserConvertor {

    public static UserResponse userToUserDto(User user) {
        UserResponse userDto = UserResponse.builder()
                .username(user.getUsername())
                .role(user.getRole())
                .build();

        return userDto;
    }
}
