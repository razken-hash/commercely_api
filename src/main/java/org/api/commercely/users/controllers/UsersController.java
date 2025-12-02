package org.api.commercely.users.controllers;

import lombok.extern.slf4j.Slf4j;
import org.api.commercely.users.dto.CreateUserDto;
import org.api.commercely.users.dto.LoginUserDto;
import org.api.commercely.users.dto.UserResponseDto;
import org.api.commercely.users.entities.User;
import org.api.commercely.users.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController()
@RequestMapping("/api/v1/users")
public class UsersController {
    private final UsersService usersService;

    @Autowired
    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @PostMapping("/register")
    public UserResponseDto register(@RequestBody CreateUserDto createUserDto) {
        User user = usersService.registerUser(createUserDto.toUser());
        log.info("User {} registered successfully", user.getName());
        return  UserResponseDto.fromUser(user);
    }

    @PostMapping("/login")
    public UserResponseDto login(@RequestBody LoginUserDto loginUserDto) {
        return  UserResponseDto.fromUser(usersService.loginUser(loginUserDto.getEmail(), loginUserDto.getPassword()));
    }
}
