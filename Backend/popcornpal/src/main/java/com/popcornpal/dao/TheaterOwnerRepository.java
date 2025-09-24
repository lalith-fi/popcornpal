package com.popcornpal.dao;

import com.popcornpal.api.TheaterOwnerAPI;
import com.popcornpal.entity.Theater;
import com.popcornpal.entity.TheaterOwner;
import com.popcornpal.entity.User;
import com.popcornpal.response.AdminTheaterOwnerResponse;
import com.popcornpal.response.OwnerTheaterResponse;
import com.popcornpal.response.TheaterOwnerResponse;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
@Transactional
public class TheaterOwnerRepository {
    @Autowired
    private EntityManager entityManager;

    public TheaterOwner findByUsername(String username) {
        // Create a query to find a user by username
        return entityManager.createQuery(
                "SELECT u FROM TheaterOwner u WHERE u.username = :username", TheaterOwner.class)
                .setParameter("username", username)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }
    public TheaterOwnerAPI save(TheaterOwner owner) {
        Session currentSession = entityManager.unwrap(Session.class);
        currentSession.persist(owner);
        return owner;
    }

    public List<TheaterOwner> findAll() {
        return entityManager.createQuery("SELECT u FROM TheaterOwner u", TheaterOwner.class)
                .getResultStream()
                .collect(Collectors.toList());
    }

public List<AdminTheaterOwnerResponse> getTheaterOwnerandTheatersCount() {
    List<Object[]> results = entityManager.createQuery(
                    "SELECT u.username, COUNT(t) FROM TheaterOwner u LEFT JOIN u.theaters t GROUP BY u.username", Object[].class)
            .getResultList();

    // Map results to TheaterOwnerResponse
    List<AdminTheaterOwnerResponse> responseList = new ArrayList<>();
    for (Object[] result : results) {
        String username = (String) result[0];
        Long theaterCount = (Long) result[1];
        responseList.add(AdminTheaterOwnerResponse.builder()
                .userName(username)
                .theaterCount(theaterCount)
                .build());
    }

    return responseList;
    }

    public List<OwnerTheaterResponse> getTheaterAndShowCount(Long ownerId) {
        List<Object[]> results = entityManager.createQuery(
                        "SELECT t.name, " +
                                "       COUNT(s.id) AS showCount " +
                                "FROM Theater t " +
                                "LEFT JOIN t.showList s " + // Assuming 'shows' is a mapped field in 'Theater'
                                "WHERE t.owner.id = :ownerId " + // Use named parameter for safety
                                "GROUP BY t.name, t.id", Object[].class) // Include 't.name' in the GROUP BY
                .setParameter("ownerId", ownerId)
                .getResultList();

        // Map results to TheaterOwnerResponse
        List<OwnerTheaterResponse> responseList = new ArrayList<>();
        for (Object[] result : results) {
            String username = (String) result[0];
            Long showCount = (Long) result[1];
            responseList.add(OwnerTheaterResponse.builder()
                    .name(username)
                    .showCount(showCount)
                    .build());
        }

        return responseList;
    }
}
