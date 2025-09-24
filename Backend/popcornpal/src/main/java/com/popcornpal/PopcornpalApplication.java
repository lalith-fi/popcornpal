package com.popcornpal;


import com.popcornpal.dao.MovieRepository;
import com.popcornpal.dao.UserRepository;
import com.popcornpal.util.DataInitializater;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication(scanBasePackages = "com.popcornpal")
public class PopcornpalApplication{

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(PopcornpalApplication.class, args);
		UserRepository userRepository = context.getBean(UserRepository.class);
		MovieRepository movieRepository = context.getBean(MovieRepository.class);


		System.out.println("is Db connected : " +DataInitializater.getInstance(userRepository, movieRepository).testDatabaseConnection());
	}

}
