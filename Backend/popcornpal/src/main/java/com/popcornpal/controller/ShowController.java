package com.popcornpal.controller;

import com.popcornpal.entity.Show;
import com.popcornpal.exception.ShowDoesNotExists;
import com.popcornpal.request.ShowRequest;
import com.popcornpal.request.ShowSeatRequest;
import com.popcornpal.response.ShowDetailsResponse;
import com.popcornpal.service.ShowService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/show")
public class ShowController {

    @Autowired
    private ShowService showService;

    @PostMapping("/addNew")
    public ResponseEntity<String> addShow(@RequestBody ShowRequest showRequest) {
        try {
            Show show = showService.addShow(showRequest);
            showService.associateShowSeats(ShowSeatRequest.builder().showId(show.getShowId()).priceOfClassicSeat(20).priceOfPremiumSeat(40).build());
            return new ResponseEntity<>("Show Successfully added", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

//    @PostMapping("/associateSeats")
//    public ResponseEntity<String> associateShowSeats(@RequestBody ShowSeatRequest showSeatRequest) {
//        try {
//            String result = showService.associateShowSeats(showSeatRequest);
//            return new ResponseEntity<>(result, HttpStatus.CREATED);
//        } catch (Exception e) {
//            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
//        }
//    }

  @GetMapping("/{showId}")
    public ResponseEntity<ShowDetailsResponse> getShowDetailsByShowID(@PathVariable Long showId) {
        System.out.println("Fetching details for Show ID: " ); // Log the input

        try {
            ShowDetailsResponse response = showService.getShowDetailsByShowID(showId);
            return ResponseEntity.ok(response);
        } catch (ShowDoesNotExists e) {
            System.err.println("Error: " + e.getMessage()); // Log the error
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            System.err.println("Unexpected Error: " + e.getMessage()); // Log unexpected errors
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

}
