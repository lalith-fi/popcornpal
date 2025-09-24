package com.popcornpal.service;

import com.popcornpal.api.TheaterOwnerAPI;
import com.popcornpal.convertor.TheaterOwnerConvertor;
import com.popcornpal.dao.TheaterOwnerRepository;
import com.popcornpal.dao.TheaterRepository;
import com.popcornpal.entity.TheaterOwner;
import com.popcornpal.entity.User;
import com.popcornpal.exception.ConflictException;
import com.popcornpal.exception.UnAuthorizedException;
import com.popcornpal.request.TheaterOwnerRequest;
import com.popcornpal.response.AdminTheaterOwnerResponse;
import com.popcornpal.response.TheaterOwnerResponse;
import com.popcornpal.util.CommonUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TheaterOwnerService {

    @Autowired
    private TheaterOwnerRepository theaterOwnerRepository;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public TheaterOwnerAPI addTheaterOwner(TheaterOwner theaterOwner)throws Exception {

        TheaterOwner owner = theaterOwnerRepository.findByUsername(theaterOwner.getUsername());
        if (owner != null) {
            throw new ConflictException();
        }
        // Encrypt the user's password before saving
        theaterOwner.setPassword(passwordEncoder.encode(theaterOwner.getPassword()));
        return theaterOwnerRepository.save(theaterOwner);
    }

    public TheaterOwnerAPI login(TheaterOwnerRequest inputUser) throws Exception {
        // Find user by username
        TheaterOwner owner = theaterOwnerRepository.findByUsername(inputUser.getUsername());
        if (owner == null) {
            throw new UnAuthorizedException();
        }
        // Check if the provided password matches the stored password
        if (passwordEncoder.matches(inputUser.getPassword(), owner.getPassword())) {
            TheaterOwnerResponse resp = TheaterOwnerConvertor.theaterOwnerToTheaterOwnerResponse(owner);
            resp.setAuthToken(CommonUtil.getToken(inputUser.getUsername(), inputUser.getPassword()));
            return resp;
        }else{
            throw new UnAuthorizedException();
        }
    }

    public List<AdminTheaterOwnerResponse> getTheaterOwners() {
        return theaterOwnerRepository.getTheaterOwnerandTheatersCount();
    }
}
