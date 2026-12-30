package com.demo.service;

import com.demo.entity.User;
import com.demo.exception.DuplicateEmailException;
import com.demo.exception.UserNotFoundException;
import com.demo.repository.UserRepository;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // CREATE USER
    public User createUser(User user) {
        log.info("Starting user creation");

        // Check duplicate email
        if (userRepository.existsByEmail(user.getEmail())) {
            log.warn("User creation rejected: duplicate email");
            throw new DuplicateEmailException("Email is already registered");
        }

        User savedUser = userRepository.save(user);
        log.info("User created successfully. UserId: {}", savedUser.getId());
        return savedUser;
    }

    // GET USER BY ID
    public User getUserById(Long id) {
        log.debug("Fetching user. UserId: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("User not found. UserId: {}", id);
                    return new UserNotFoundException("User not found with ID: " + id);
                });

        log.info("User fetched successfully. UserId: {}", id);
        return user;
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        log.debug("Fetching all users");
        return userRepository.findAll();
    }

    // DELETE USER
    public void deleteUser(Long id) {
        log.debug("Deleting user. UserId: {}", id);
        User user = getUserById(id);
        userRepository.delete(user);
        log.info("User deleted successfully. UserId: {}", id);
    }
}
