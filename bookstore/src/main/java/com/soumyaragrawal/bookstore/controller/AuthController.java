package com.soumyaragrawal.bookstore.controller;

import com.soumyaragrawal.bookstore.dto.SigninRequest;
import com.soumyaragrawal.bookstore.dto.SigninResponse;
import com.soumyaragrawal.bookstore.dto.SignupRequest;

import com.soumyaragrawal.bookstore.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
//@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    @PostMapping("/signup")
    public void signup(@RequestBody SignupRequest signUpDto){
        authService.signup(signUpDto);
    }

    @PostMapping("/signin")

    public ResponseEntity<SigninResponse> login(@RequestBody SigninRequest signInRequest){
        System.out.println(1);
        return new ResponseEntity<>(authService.signin(signInRequest), HttpStatus.OK);
    }

    @GetMapping("/private")

    public String get(){
        return "hello";
    }
}
