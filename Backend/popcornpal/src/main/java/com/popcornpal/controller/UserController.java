package com.popcornpal.controller;


import com.popcornpal.convertor.UserConvertor;
import com.popcornpal.entity.User;
import com.popcornpal.request.UserRequest;
import com.popcornpal.response.UserResponse;
import com.popcornpal.service.UserService;
import jakarta.validation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody @Valid User user) throws Exception{
        return userService.register(user);
    }

    @GetMapping("/{username}")
    public User getUser(@PathVariable String username) {
        return userService.findByUsername(username);
    }
    @PostMapping("/login")
    public UserResponse login(@RequestBody @Valid UserRequest userRequest) throws Exception {
            return userService.login(userRequest);
    }
}
