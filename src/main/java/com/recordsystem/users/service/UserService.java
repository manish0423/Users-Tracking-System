package com.recordsystem.users.service;

import com.recordsystem.users.dto.LoginRequest;
import com.recordsystem.users.dto.SignupRequest;
import com.recordsystem.users.dto.UserResponse;
import com.recordsystem.users.exception.AccountBlockedException;
import com.recordsystem.users.exception.InvalidCredentialsException;
import com.recordsystem.users.exception.UserNotFoundException;
import com.recordsystem.users.exception.UsernameAlreadyExistsException;
import com.recordsystem.users.model.User;
import com.recordsystem.users.repository.CommonRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    CommonRepository commonRepository;

    public UserService(CommonRepository commonRepository) {
        this.commonRepository = commonRepository;
    }

    public UserResponse signUp(SignupRequest signupRequest) {
        try {
            User user = new User();
            user.setUsername(signupRequest.getUsername());
            user.setPassword(signupRequest.getPassword());
            user.setRole("USER");
            user.setStatus("ACTIVE");
            user.setDeleted(false);

            // TODO: Hash password (we’ll add next step)
            commonRepository.saveUser(user);

            // After saving, fetch user to get ID
            User savedUser = commonRepository.findByUsername(user.getUsername());

            return new UserResponse(
                    savedUser.getId(),
                    savedUser.getUsername(),
                    savedUser.getRole(),
                    savedUser.getStatus()
            );

        } catch (DuplicateKeyException e) {
            throw new UsernameAlreadyExistsException("Username already exists");
        }
    }

    public UserResponse login(LoginRequest request) {

        User user = commonRepository.findByUsername(request.getUsername());

        if (user == null) {
            throw new UserNotFoundException("User Not Found");
        }

        if (!user.getStatus().equals("ACTIVE")) {
            throw new AccountBlockedException("Account is blocked");
        }

        if (!user.getPassword().equals(request.getPassword())) {
            throw new InvalidCredentialsException("Invalid username or password");        }

        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                user.getStatus()
        );
    }

}
