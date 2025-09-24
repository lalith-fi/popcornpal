package com.popcornpal.response;

import com.popcornpal.api.UserAPI;
import com.popcornpal.enums.Gender;
import com.popcornpal.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse implements UserAPI {

    private Long id;
    private String username;
    private Role role;
    private String authToken;
}
