package com.wipro.librarymanagementsystem.service;


import com.wipro.librarymanagementsystem.entity.User;
import com.wipro.librarymanagementsystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Register new user
    public User register(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password); // plain password (simple, no encryption)
        return userRepository.save(user);
    }

    // Login
    public Optional<User> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(user -> user.getPassword().equals(password));
    }
}
