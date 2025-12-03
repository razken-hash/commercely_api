package org.api.commercely.users.controllers;

import jakarta.validation.Valid;
import org.api.commercely.users.dto.*;
import org.api.commercely.users.entities.User;
import org.api.commercely.users.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UsersController {

    private final UserService userService;

    public UsersController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@Valid @RequestBody CreateUserDto createUserDto) {
        System.out.println("Login User: " + createUserDto);
        User user = userService.registerUser(createUserDto.toUser(createUserDto.getPassword()));
        return ResponseEntity.ok(UserResponseDto.fromUser(user));
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> login(@Valid @RequestBody LoginUserDto loginUserDto) {
        System.out.println("Login User: " + loginUserDto);
        User user = userService.loginUser(loginUserDto.getEmail(), loginUserDto.getPassword());
        return ResponseEntity.ok(UserResponseDto.fromUser(user));
    }
}
