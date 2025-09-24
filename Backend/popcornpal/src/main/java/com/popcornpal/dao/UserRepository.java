package com.popcornpal.dao;

import com.popcornpal.dto.AdminUserDisplayDTO;
import com.popcornpal.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;



@Repository
@Transactional
public class UserRepository {

 @Autowired
 private  EntityManager entityManager;

 @Autowired
 private DataSource dataSource;

public  int count() {
    // Create a query to count the number of users in the database
    Query query = entityManager.createNativeQuery("SELECT COUNT(*) FROM USER");
    return ((Number) query.getSingleResult()).intValue();
}


 public User findByUsername(String username) {
  // Create a query to find a user by username
  TypedQuery<User> query = entityManager.createQuery(
          "SELECT u FROM User u WHERE u.username = :username", User.class);
  query.setParameter("username", username);

  // Get the single result or return null if no user found
  return query.getResultStream().findFirst().orElse(null);
 }

 public User save(User user) {
  Session currentSession = entityManager.unwrap(Session.class);
  currentSession.persist(user);
  return user;
 }

 public User findById(Long id) {
  return entityManager.find(User.class, id);
 }

 public void delete(User user) {
  if (entityManager.contains(user)) {
   entityManager.remove(user);
  } else {
   entityManager.remove(entityManager.merge(user));
  }
 }

 public Connection getConenction() throws Exception {

  Connection connection = dataSource.getConnection();
  return connection;

 }

 public List<AdminUserDisplayDTO> getUserAndBookingCount(){
  Query query = entityManager.createNativeQuery(
          "SELECT u.username, COUNT(t.ticket_id) as bookingCount " +
                  "FROM USER u " +
                  "LEFT JOIN TICKETS t ON u.id = t.user_id " +
                  "GROUP BY u.id;"
  );
  List<Object[]> results = query.getResultList();

  // Map the results to the DTO
  List<AdminUserDisplayDTO> userDisplayDTOList = new ArrayList<>();
  for (Object[] result : results) {
      if(((Number) result[1]).intValue() != 0) {
          userDisplayDTOList.add(
                  AdminUserDisplayDTO.builder()
                          .userName((String) result[0])
                          .bookingCount(((Number) result[1]).intValue())
                          .build()
          );
      }
  }

  return userDisplayDTOList;
 }

}
