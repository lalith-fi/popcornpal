package com.popcornpal.controller;

import com.popcornpal.api.TheaterOwnerAPI;
import com.popcornpal.entity.User;
import com.popcornpal.exception.UnAuthorizedException;
import com.popcornpal.request.TheaterOwnerRequest;
import com.popcornpal.request.UserRequest;
import com.popcornpal.response.*;
import com.popcornpal.service.ShowService;
import com.popcornpal.service.TheaterOwnerService;
import com.popcornpal.service.TheaterService;
import com.popcornpal.service.UserService;
import com.popcornpal.util.CommonUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Pair;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/theaterOwner")
public class TheaterOwnerController {

    @Autowired
    public TheaterOwnerService theaterOwnerService;

    @Autowired
    public UserService userService;

    @Autowired
    public TheaterService theaterService;

    @Autowired
    public ShowService showService;

    @PostMapping("/login")
    public TheaterOwnerAPI login(@RequestBody @Valid TheaterOwnerRequest userRequest) throws Exception {
        return theaterOwnerService.login(userRequest);
    }

    @GetMapping("/theaterVsShowCount")
    public ResponseEntity<List<OwnerTheaterResponse>> getRegisteredTheaters(@RequestHeader("Authorization") String token) throws UnAuthorizedException {
        Pair<String, String> creds = CommonUtil.getuserCredsFromToken(token);
        User user = userService.findUser(creds.getFirst(), creds.getSecond());
        if(user == null) {
            throw new UnAuthorizedException("Invalid credentials");
        }
        List<OwnerTheaterResponse> theaters = theaterService.getTheatersByOwner(user.getId());
        return ResponseEntity.ok(theaters);
    }

    @GetMapping("/show-occupancy")
    public ResponseEntity<List<TheaterOccupancyResponse>> getShowOccupancyForOwner(@RequestHeader("Authorization") String token) throws Exception{
        Pair<String, String> creds = CommonUtil.getuserCredsFromToken(token);
        User user = userService.findUser(creds.getFirst(), creds.getSecond());
        if(user == null) {
            throw new UnAuthorizedException("Invalid credentials");
        }
        List<TheaterOccupancyResponse> response = showService.getShowOccupancyByOwner(user.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/theaterList")
    public ResponseEntity<List<TheaterResponse>> getTheaterList(@RequestHeader("Authorization") String token) throws UnAuthorizedException {
        Pair<String, String> creds = CommonUtil.getuserCredsFromToken(token);
        User user = userService.findUser(creds.getFirst(), creds.getSecond());
        if(user == null) {
            throw new UnAuthorizedException("Invalid credentials");
        }
        List<TheaterResponse> theaters = theaterService.getTheatersByOwnerId(user.getId());
        return ResponseEntity.ok(theaters);
    }

}
