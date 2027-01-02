package com.gatekeeper.smart_api_gateway.controllers;


import com.gatekeeper.smart_api_gateway.entity.User;
import com.gatekeeper.smart_api_gateway.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {


    private UserService userService;

    public UserController(UserService userService){

        this.userService = userService;
    }


    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user){

        return ResponseEntity.ok(userService.createUser(user));
    }


    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){

        return ResponseEntity.ok(userService.getAllUsers());
    }

}
