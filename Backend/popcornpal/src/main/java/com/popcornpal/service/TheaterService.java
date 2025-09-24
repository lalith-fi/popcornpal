package com.popcornpal.service;

import com.popcornpal.convertor.TheaterConvertor;
import com.popcornpal.dao.ShowRepository;
import com.popcornpal.dao.TheaterOwnerRepository;
import com.popcornpal.dao.TheaterRepository;
import com.popcornpal.entity.Show;
import com.popcornpal.entity.Theater;
import com.popcornpal.entity.TheaterOwner;
import com.popcornpal.entity.TheaterSeat;
import com.popcornpal.enums.SeatType;
import com.popcornpal.exception.TheaterIsExist;
import com.popcornpal.exception.TheaterIsNotExist;
import com.popcornpal.exception.UnAuthorizedException;
import com.popcornpal.request.TheaterRequest;
import com.popcornpal.request.TheaterSeatRequest;
import com.popcornpal.response.OwnerTheaterResponse;
import com.popcornpal.response.TheaterResponse;
import com.popcornpal.util.CommonUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Pair;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.popcornpal.response.ShowResponse;
import com.popcornpal.response.TheaterShowResponse;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TheaterService {

	@Autowired
	private TheaterRepository theaterRepository;

	@Autowired
	private TheaterOwnerRepository theaterOwnerRepository;

	private ShowRepository showRepository;
	private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(); // Or inject this

	public Theater addTheater(TheaterRequest theaterRequest) throws TheaterIsExist {
		if (theaterRepository.findByAddress(theaterRequest.getAddress()) != null) {
			throw new TheaterIsExist();
		}
		
		Theater theater = TheaterConvertor.theaterDtoToTheater(theaterRequest);

		theaterRepository.save(theater);
		return theater;
	}

	public TheaterOwner authenticateTheaterOwner(String token) {
		try {
			Pair<String,String> creds = CommonUtil.getuserCredsFromToken(token);
			return this.findTheaterOwner(creds.getFirst(), creds.getSecond());
		}catch (UnAuthorizedException e){
			return null;
		}

	}

	public TheaterOwner findTheaterOwner(String userName, String password) {
		TheaterOwner theaterOwner = theaterOwnerRepository.findByUsername(userName);
		if (theaterOwner != null) {
			// Check if the provided password matches the stored password
			if (passwordEncoder.matches(password, theaterOwner.getPassword())) {
				return theaterOwner;
			}
		}
		return null;
	}

	public String addTheaterSeat(TheaterSeatRequest entryDto) throws TheaterIsNotExist {
		if (theaterRepository.findByAddress(entryDto.getAddress()) == null) {
			throw new TheaterIsNotExist();
		}
		
		Integer noOfSeatsInRow = entryDto.getNoOfSeatInRow();
		Integer noOfPremiumSeats = entryDto.getNoOfPremiumSeat();
		Integer noOfClassicSeat = entryDto.getNoOfClassicSeat();
		String address = entryDto.getAddress();

		Theater theater = theaterRepository.findByAddress(address);

		List<TheaterSeat> seatList = theater.getTheaterSeatList();

		int counter = 1;
		int fill = 0;
		char ch = 'A';

		for (int i = 1; i <= noOfClassicSeat; i++) {
			String seatNo = Integer.toString(counter) + ch;

			ch++;
			fill++;
			if (fill == noOfSeatsInRow) {
				fill = 0;
				counter++;
				ch = 'A';
			}

			TheaterSeat theaterSeat = TheaterSeat.builder()
					.seatNo(seatNo)
					.seatType(SeatType.CLASSIC)
					.theater(theater)
					.build();
			seatList.add(theaterSeat);
		}

		for (int i = 1; i <= noOfPremiumSeats; i++) {
			String seatNo = Integer.toString(counter) + ch;

			ch++;
			fill++;
			if (fill == noOfSeatsInRow) {
				fill = 0;
				counter++;
				ch = 'A';
			}

			TheaterSeat theaterSeat = TheaterSeat.builder()
					.seatNo(seatNo)
					.seatType(SeatType.PREMIUM)
					.theater(theater)
					.build();

			seatList.add(theaterSeat);
		}

		theaterRepository.save(theater);

		return "Theater Seats have been added successfully";
	}

    public List<TheaterShowResponse> getShowsForMovie(Long movieId) {
        // Fetch all theaters with their shows
        List<Theater> theaters = theaterRepository.findAll();

        // Filter shows for the specified movie and map to response DTOs
        List<TheaterShowResponse> response = new ArrayList<>();
        for (Theater theater : theaters) {
            // Filter shows in this theater for the given movie
            List<Show> movieShows = theater.getShowList().stream()
                    .filter(show -> show.getMovie().getId().equals(movieId))
                    .toList();

            if (!movieShows.isEmpty()) {
                // Map shows to ShowResponse
                List<ShowResponse> showResponses = movieShows.stream()
                        .map(show -> ShowResponse.builder()
                                .showId(show.getShowId())
                                .time(show.getTime())
                                .date(show.getDate())
                                .build())
                        .collect(Collectors.toList());

                // Add theater and its shows to the response
                response.add(TheaterShowResponse.builder()
                        .name(theater.getName())
                        .address(theater.getAddress())
                        .shows(showResponses)
                        .build());
            }
        }

        return response;
    }

	public List<TheaterResponse> getMyTheaters(Long userId) {
		List<Theater>  theaterList =  theaterRepository.findByOwnerId(userId);
		if(theaterList.isEmpty()){
			throw new TheaterIsNotExist();
		}
		return theaterList.stream().map(TheaterConvertor::theaterToTheaterResponse).toList();
	}

	public List<OwnerTheaterResponse> getTheatersByOwner(Long ownerId) {
		return theaterOwnerRepository.getTheaterAndShowCount(ownerId);
	}

	public List<TheaterResponse> getTheatersByOwnerId(Long ownerId) {
		return theaterRepository.findByOwnerId(ownerId).stream().map(TheaterConvertor::theaterToTheaterResponse).toList();
	}

}
