package com.popcornpal.service;

import com.popcornpal.convertor.UserConvertor;
import com.popcornpal.dao.UserRepository;
import com.popcornpal.dto.AdminUserDisplayDTO;
import com.popcornpal.dto.UserDTO;
import com.popcornpal.entity.User;
import com.popcornpal.enums.Role;
import com.popcornpal.exception.ConflictException;
import com.popcornpal.exception.UnAuthorizedException;
import com.popcornpal.request.UserRequest;
import com.popcornpal.response.TheaterResponse;
import com.popcornpal.response.UserResponse;
import com.popcornpal.util.CommonUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;


@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(); // Or inject this

    public User register(User user) throws Exception {
        User inpUser = userRepository.findByUsername(user.getUsername());
        if (inpUser != null) {
            throw new ConflictException();
        }
        if(user.getRole() != Role.USER)
            throw new UnAuthorizedException("you can only create a normal user");
//        User user = UserConvertor.userDtoToUser(userRequest);
        // Encrypt the user's password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public UserResponse login(UserRequest inputUser) throws UnAuthorizedException {
        // Find user by username
        User user = userRepository.findByUsername(inputUser.getUsername());
        if (user == null) {
            throw new UnAuthorizedException();
        }
        // Check if the provided password matches the stored password
        if (passwordEncoder.matches(inputUser.getPassword(), user.getPassword()) && inputUser.getRole().equals(user.getRole())) {
            UserResponse resp = UserConvertor.userToUserDto(user);
            resp.setAuthToken(CommonUtil.getToken(user.getUsername(), inputUser.getPassword()));
            return resp;
        }else{
            throw new UnAuthorizedException();
        }

    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User findUser(String userName, String password){
        User user = userRepository.findByUsername(userName);
        if (user != null) {
            // Check if the provided password matches the stored password
            if (passwordEncoder.matches(password, user.getPassword())) {
                return user;
            }
        }
        return null;
    }

    public List<AdminUserDisplayDTO> getAllUsers() {
        return userRepository.getUserAndBookingCount();
    }

}
