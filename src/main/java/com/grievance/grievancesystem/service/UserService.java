package com.grievance.grievancesystem.service;

import com.grievance.grievancesystem.entity.User;
import com.grievance.grievancesystem.entity.UserType;
import com.grievance.grievancesystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> getUserById(Integer userId) {
        return userRepository.findById(userId);
    }

    public User saveUser(User user) {

        // 🔥 REQUIRED DEFAULTS (DB NOT NULL FIX)
        if (user.getPasswordHash() == null) {
            user.setPasswordHash("DUMMY_PASSWORD");
        }

        if (user.getIsActive() == null) {
            user.setIsActive(true);   // ✅ CORRECT METHOD
        }

        if (user.getCreatedAt() == null) {
            user.setCreatedAt(LocalDateTime.now());
        }

        // Hackathon safety
        if (user.getUserType() == null) {
            user.setUserType(UserType.CITIZEN);
        }

        if (user.getPhone() == null) {
            user.setPhone("9999999999"); // dummy phone (NOT NULL fix)
        }

        return userRepository.save(user);
    }
}
