package com.example.demo.service;

import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerUser(UserDto userDto) {
        if (userRepository.findByNationalId(userDto.getNationalId()).isPresent()) {
            throw new RuntimeException("User with this National ID already exists");
        }
        
        User user = new User();
        user.setFullName(userDto.getFullName());
        user.setNationalId(userDto.getNationalId());
        // In a real app, hash the password using BCrypt
        user.setPassword(userDto.getPassword());
        user.setRole("VOTER");
        
        return userRepository.save(user);
    }

    public User loginUser(String nationalId, String password) {
        Optional<User> userOptional = userRepository.findByNationalId(nationalId);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            // In a real app, use BCrypt to check the password
            if (user.getPassword().equals(password)) {
                return user;
            }
        }
        throw new RuntimeException("Invalid credentials");
    }
}
