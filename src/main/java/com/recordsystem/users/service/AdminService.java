package com.recordsystem.users.service;

import com.recordsystem.users.dto.UserResponse;
import com.recordsystem.users.exception.UserNotFoundException;
import com.recordsystem.users.model.User;
import com.recordsystem.users.repository.CommonRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminService {

    private final CommonRepository commonRepository;

    public AdminService( CommonRepository commonRepository){
        this.commonRepository=commonRepository;
    }

    public UserResponse findUser(String username){
        User user= commonRepository.findByUsername(username);
        if(user == null)
            throw new UserNotFoundException("User Not Found");
        return new UserResponse(user.getId(),
                user.getUsername(),
                user.getRole(),
                user.getStatus());
    }

    public List<UserResponse> findAllUsers(){
        List<User> userList=commonRepository.findAllActiveUsers();
        if(userList==null)
            throw new UserNotFoundException("No Active User Present Now");
        List<UserResponse> userResponses=new ArrayList<>();
        for(User u:userList){
            userResponses.add(new UserResponse(u.getId(),
                    u.getUsername(),
                    u.getRole(),
                    u.getStatus()));
        }
        return userResponses;
    }

    public UserResponse blockUser(String username){
        User user= commonRepository.blockUserByUsername(username);
        if(user == null)
            throw new UserNotFoundException("User Not Found");
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                user.getStatus()
        );
    }

    public UserResponse unBlockUser(String username){
        User user= commonRepository.unBlockUserByUsername(username);
        if(user == null)
            throw new UserNotFoundException("User Not Found");
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                user.getStatus()
        );
    }

    public UserResponse deleteUser(String username){
        User user = commonRepository.deleteUser(username);
        if(user == null)
            throw new UserNotFoundException("User Not Found");
        return new UserResponse(user.getId(),
                user.getUsername(),
                user.getRole(),
                user.getStatus());
    }

}
