package com.scaler.mslearning.controller;

import com.scaler.mslearning.dtos.*;
import com.scaler.mslearning.models.Token;
import com.scaler.mslearning.models.User;
import com.scaler.mslearning.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/singup")
    private UserResponseDto singUp(@RequestBody UserRequestDto userRequestDto) {
        User user = userService.singUp(userRequestDto.getEmail(), userRequestDto.getName(), userRequestDto.getPassword());
        return UserResponseDto.from(user);
    }

    @PostMapping("/login")
    private TokenDto login(@RequestBody LoginRequestDto loginRequestDto) {
        Token loginToken = userService.login(loginRequestDto.getEmail(), loginRequestDto.getPassword());
        return TokenDto.from(loginToken);
    }

    @PostMapping("/logout")
    private ResponseEntity<Void> logout(@RequestBody LogoutRequestDto logoutRequestDto) {
        try {
            userService.Logout(logoutRequestDto.getToken());
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/validate/{token}")
    private UserResponseDto Validate(@PathVariable("token") String token) {
        User validatedUser  = userService.Validate(token);
        return UserResponseDto.from(validatedUser);
    }
}
