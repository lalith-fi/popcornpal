package com.popcornpal.service;


import com.popcornpal.convertor.ShowConvertor;
import com.popcornpal.dao.MovieRepository;
import com.popcornpal.dao.ShowRepository;
import com.popcornpal.dao.TheaterRepository;
import com.popcornpal.entity.*;
import com.popcornpal.enums.SeatType;
import com.popcornpal.exception.ConflictException;
import com.popcornpal.exception.MovieDoesNotExists;
import com.popcornpal.exception.ShowDoesNotExists;
import com.popcornpal.exception.TheaterDoesNotExists;
import com.popcornpal.request.ShowRequest;
import com.popcornpal.request.ShowSeatRequest;
import com.popcornpal.response.ShowDetailsResponse;

import com.popcornpal.response.TheaterOccupancyResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ShowService {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private ShowRepository showRepository;

    public Show addShow(ShowRequest showRequest) throws Exception{
        Show show = ShowConvertor.showDtoToShow(showRequest);

        Movie movieOpt = movieRepository.findById(showRequest.getMovieId());

        if(showRepository.findByTimeAndDateAndMovieId(showRequest.getTime(), showRequest.getDate(), showRequest.getMovieId()) != null) {
            throw new ConflictException("Show already exists for the given time and date");
        }
        if (movieOpt == null) {
            throw new MovieDoesNotExists();
        }

        Theater theaterOpt = theaterRepository.findById(showRequest.getTheaterId());

        if (theaterOpt == null) {
            throw new TheaterDoesNotExists();
        }

        Theater theater = theaterOpt;
        Movie movie = movieOpt;

        show.setMovie(movie);
        show.setTheater(theater);
        show = showRepository.save(show);

        movie.getShows().add(show);
        theater.getShowList().add(show);

        movieRepository.save(movie);
        theaterRepository.save(theater);

        return show;
    }

    public String associateShowSeats(ShowSeatRequest showSeatRequest) throws ShowDoesNotExists {
        Optional<Show> showOpt = showRepository.findById(showSeatRequest.getShowId());

        if (showOpt.isEmpty()) {
            throw new ShowDoesNotExists();
        }

        Show show = showOpt.get();
        Theater theater = show.getTheater();

        List<TheaterSeat> theaterSeatList = theater.getTheaterSeatList();

        List<ShowSeat> showSeatList = show.getShowSeatList() == null ? new ArrayList<>() : show.getShowSeatList();

        for (TheaterSeat theaterSeat : theaterSeatList) {
            ShowSeat showSeat = new ShowSeat();
            showSeat.setTheaterSeat(theaterSeat);

            if (showSeat.getTheaterSeat().getSeatType().equals(SeatType.CLASSIC)) {
                showSeat.setPrice((showSeatRequest.getPriceOfClassicSeat()));
            } else {
                showSeat.setPrice(showSeatRequest.getPriceOfPremiumSeat());
            }

            showSeat.setShow(show);
            showSeat.setIsAvailable(Boolean.TRUE);
            showSeat.setIsFoodContains(Boolean.FALSE);

            showSeatList.add(showSeat);
        }
        show.setShowSeatList(showSeatList);
        showRepository.save(show);

        return "Show seats have been associated successfully";
    }

    public ShowDetailsResponse getShowDetailsByShowID(Long showId) {
        System.out.println("Service Layer: Fetching Show ID: " + showId);
    
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new ShowDoesNotExists("Show with ID " + showId + " does not exist"));
    
        // Validate related entities
        if (show.getMovie() == null) {
            throw new RuntimeException("Movie not found for Show ID " + showId);
        }
    
        if (show.getTheater() == null) {
            throw new RuntimeException("Theater not found for Show ID " + showId);
        }
    
        System.out.println("Found Show: ");
    
        return ShowConvertor.convertToShowDetailsResponse(show);
    }

    public List<TheaterOccupancyResponse> getShowOccupancyByOwner(Long ownerId) {
        return showRepository.calculateTheaterOccupancyForOwner(ownerId);
    }

}
