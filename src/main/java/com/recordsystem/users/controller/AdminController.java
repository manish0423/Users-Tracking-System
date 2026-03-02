package com.recordsystem.users.controller;

import com.recordsystem.users.dto.UserResponse;
import com.recordsystem.users.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/admin")
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService){
        this.adminService=adminService;
    }

    @GetMapping("/block/{username}")
    public ResponseEntity<UserResponse> blockUser(@PathVariable String username){
        UserResponse userResponse = adminService.blockUser(username);
        return ResponseEntity.ok(userResponse);
    }

    @GetMapping("/testunblock/{username}")
    public ResponseEntity<UserResponse> unBlockUser(@PathVariable String username){
        UserResponse userResponse = adminService.unBlockUser(username);
        return ResponseEntity.ok(userResponse);
    }

    @GetMapping("/find/{username}")
    public ResponseEntity<UserResponse> findUser(@PathVariable String username){
        UserResponse userResponse= adminService.findUser(username);
        return ResponseEntity.ok(userResponse);
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<UserResponse>> findAllUsers(){
        List<UserResponse> userResponses = adminService.findAllUsers();
        return ResponseEntity.ok(userResponses);
    }

    @DeleteMapping("/delete/{username}")
    public ResponseEntity<UserResponse> deleteUser(@PathVariable String username){
        UserResponse userResponse = adminService.deleteUser(username);
        return ResponseEntity.ok(userResponse);
    }
}
