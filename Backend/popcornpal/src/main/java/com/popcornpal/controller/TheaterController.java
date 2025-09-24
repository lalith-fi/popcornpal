package com.popcornpal.controller;

import com.popcornpal.entity.Theater;
import com.popcornpal.entity.TheaterOwner;
import com.popcornpal.entity.User;
import com.popcornpal.request.TheaterOwnerRequest;
import com.popcornpal.request.TheaterRequest;
import com.popcornpal.request.TheaterSeatRequest;
import com.popcornpal.response.TheaterResponse;
import com.popcornpal.response.TheaterShowResponse;
import com.popcornpal.service.TheaterService;
import com.popcornpal.service.UserService;
import com.popcornpal.util.CommonUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Pair;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/theater")
public class TheaterController {

	@Autowired
	private TheaterService theaterService;

	@Autowired
	private UserService userService;

	@PostMapping("/addNew")
	public ResponseEntity<Theater> addTheater(@RequestBody @Valid TheaterRequest request, @RequestHeader("Authorization") String token) {
		try {
			TheaterOwner owner = theaterService.authenticateTheaterOwner(token);
			if(owner == null){
				return new ResponseEntity<>(null, HttpStatus.UNAUTHORIZED);
			}
			request.setOwner(owner);
			Theater result = theaterService.addTheater(request);
			return new ResponseEntity<>(result, HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping("/addTheaterSeat")
	public ResponseEntity<String> addTheaterSeat(@RequestBody @Valid TheaterSeatRequest entryDto, @RequestHeader("Authorization") String token) {
		try {
			TheaterOwner owner = theaterService.authenticateTheaterOwner(token);
			if(owner == null){
				return new ResponseEntity<>("UnAuthorized", HttpStatus.UNAUTHORIZED);
			}
			String result = theaterService.addTheaterSeat(entryDto);
			return new ResponseEntity<>(result, HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping("/shows/{movieId}")
	public ResponseEntity<List<TheaterShowResponse>> getShowsForMovie(@PathVariable Long movieId) {
		List<TheaterShowResponse> response = theaterService.getShowsForMovie(movieId);
		if (response.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@GetMapping("/getMyTheaters")
	public ResponseEntity<List<TheaterResponse>> getMyTheaters(@RequestHeader("Authorization") String token) throws Exception {
		Pair<String, String> creds = CommonUtil.getuserCredsFromToken(token);
		User user = userService.findUser(creds.getFirst(), creds.getSecond());
		List<TheaterResponse> response = theaterService.getMyTheaters(user.getId());
		if (response.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}

