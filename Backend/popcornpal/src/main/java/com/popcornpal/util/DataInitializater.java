package com.popcornpal.util;

import com.popcornpal.dao.MovieRepository;
import com.popcornpal.dao.UserRepository;
import com.popcornpal.entity.User;
import com.popcornpal.enums.Gender;
import com.popcornpal.enums.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.sql.Connection;

public class DataInitializater {

    private static DataInitializater instance;

    private UserRepository userRepository;
    private MovieRepository movieRepository;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    private DataInitializater(UserRepository userRepository, MovieRepository movieRepository) {
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }
    // Step 3: Public method to provide access to the Singleton instance
    public static synchronized DataInitializater getInstance( UserRepository userRepository, MovieRepository movieRepository) {
        if (instance == null) {
            instance = new DataInitializater(userRepository, movieRepository);
            instance.initializeData();
        }
        return instance;
    }

    private void initializeData() {
            if(userRepository.count() > 0) {
                System.out.println("Data already initialized!");
                return;
            }
            User adminUser = User.builder()
                            .username("admin")
                    .password(passwordEncoder.encode("admin@123"))
                    .age(100)
                    .gender(Gender.OTHER)
                    .role(Role.ADMIN)
                    .build();
            userRepository.save(adminUser);
            System.out.println("Admin user created! - username: admin, password: admin@123");

            User testUser = User.builder()
                    .username("test")
                    .password(passwordEncoder.encode("test"))
                    .age(30)
                    .gender(Gender.MALE)
                    .role(Role.USER)
                    .build();
            userRepository.save(testUser);
            System.out.println("test user created! - username: test, password: test");

    }
    public boolean testDatabaseConnection() {
        try {
            System.out.println("Checking the DB Connection @HealthCheckService.isDBConnected()");
            try(Connection connection = userRepository.getConenction()){
                // automaticLly deletes the CONNECTION
            }
            return true;
        } catch (Exception e) {
            System.out.println("ERROR: Unable to connect to HealthCheckService: " + e.getStackTrace());
            e.printStackTrace();
            return false;
        }

    }
}
