package com.popcornpal.dao;

import com.popcornpal.entity.Theater;
import com.popcornpal.entity.TheaterOwner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface TheaterRepository extends JpaRepository<Theater, Integer> {
    Theater findByAddress(String address);

    Theater findById(Long theaterId);
    List<Theater> findByOwnerId(Long ownerId);
}
