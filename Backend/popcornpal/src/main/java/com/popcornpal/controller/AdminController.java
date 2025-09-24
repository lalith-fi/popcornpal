package com.popcornpal.controller;

import com.popcornpal.api.TheaterOwnerAPI;
import com.popcornpal.dto.AdminUserDisplayDTO;
import com.popcornpal.entity.TheaterOwner;
import com.popcornpal.entity.User;
import com.popcornpal.enums.Role;
import com.popcornpal.exception.UnAuthorizedException;
import com.popcornpal.request.TheaterOwnerRequest;
import com.popcornpal.response.AdminTheaterOwnerResponse;
import com.popcornpal.response.TheaterOwnerResponse;
import com.popcornpal.response.TheaterResponse;
import com.popcornpal.response.UserResponse;
import com.popcornpal.service.TheaterOwnerService;
import com.popcornpal.service.UserService;
import com.popcornpal.syncronization.MovieSyncHandler;
import com.popcornpal.util.CommonUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Pair;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;
    @Autowired
    private TheaterOwnerService theaterOwnerService;


    // Admin authentication check
    private void authenticateAdmin(String token) throws UnAuthorizedException {
        Pair<String, String> creds = CommonUtil.getuserCredsFromToken(token);
        User user  = userService.findUser(creds.getFirst(), creds.getSecond());
        if (user == null || user.getRole() != Role.ADMIN) {
            throw new UnAuthorizedException("You are not authorized to access this resource");
        }
    }

    // Endpoint to get all users
    @GetMapping("/users")
    public List<AdminUserDisplayDTO> getAllUsers(@RequestHeader("Authorization") String token) throws UnAuthorizedException {
        authenticateAdmin(token);
        return userService.getAllUsers();
    }

    @PostMapping("/addTheaterOwner")
    public TheaterOwnerAPI addTheaterOwner(@RequestBody @Valid TheaterOwner theaterOwner, @RequestHeader("Authorization") String token) throws Exception {
        authenticateAdmin(token);
        return theaterOwnerService.addTheaterOwner(theaterOwner);
    }

    @GetMapping("/syncMovies")
    public void syncMovies(@RequestHeader("Authorization") String token) throws UnAuthorizedException {
        authenticateAdmin(token);
        MovieSyncHandler.syncMovies();
    }

    @GetMapping("/theater-owners")
    public ResponseEntity<List<AdminTheaterOwnerResponse>> getTheaterOwners(@RequestHeader("Authorization") String token) {
        try {
            authenticateAdmin(token); // Ensure the user is an admin
            List<AdminTheaterOwnerResponse> theaterOwners = theaterOwnerService.getTheaterOwners();
            return ResponseEntity.ok(theaterOwners);
        } catch (UnAuthorizedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }


}
