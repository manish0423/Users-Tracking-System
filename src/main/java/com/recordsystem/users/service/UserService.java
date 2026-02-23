package com.recordsystem.users.service;

import com.recordsystem.users.model.User;
import com.recordsystem.users.repository.UserRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String signUp(User user) {
        try {
            // Always force public signup to USER
            user.setRole("USER");
            user.setStatus("ACTIVE");
            user.setDeleted(false);

            // TODO: Hash password (we’ll add next step)
            userRepository.saveUser(user);
            return "User registered successfully";

        } catch (DuplicateKeyException e) {
            return "Username already exists";
        }
    }

}
