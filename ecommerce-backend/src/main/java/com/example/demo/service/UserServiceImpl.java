package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.exception.EmailAlreadyExistsException;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Register User
    @Override
    public User registerUser(User user) {

        // Check if email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "Email is already registered: " + user.getEmail());
        }

        // Encrypt Password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Set Default Role
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("ROLE_USER");
        } else if (!user.getRole().startsWith("ROLE_")) {
            user.setRole("ROLE_" + user.getRole().toUpperCase());
        }

        return userRepository.save(user);
    }

    // Get All Users
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get User By ID
    @Override
    public User getUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with ID: " + id));
    }

    // Update User
    @Override
    public User updateUser(Long id, User user) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with ID: " + id));

        // Check if email is changed and already exists
        if (!existingUser.getEmail().equals(user.getEmail())
                && userRepository.existsByEmail(user.getEmail())) {

            throw new EmailAlreadyExistsException(
                    "Email is already registered: " + user.getEmail());
        }

        // Update Name
        existingUser.setName(user.getName());

        // Update Email
        existingUser.setEmail(user.getEmail());

        // Update Password if provided
        if (user.getPassword() != null && !user.getPassword().isBlank()) {
            existingUser.setPassword(
                    passwordEncoder.encode(user.getPassword()));
        }

        // Update Role if provided
        if (user.getRole() != null && !user.getRole().isBlank()) {

            if (!user.getRole().startsWith("ROLE_")) {
                existingUser.setRole("ROLE_" + user.getRole().toUpperCase());
            } else {
                existingUser.setRole(user.getRole());
            }
        }

        return userRepository.save(existingUser);
    }

    // Delete User
    @Override
    public void deleteUser(Long id) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with ID: " + id));

        userRepository.delete(existingUser);
    }
}