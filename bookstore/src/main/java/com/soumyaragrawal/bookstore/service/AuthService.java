package com.soumyaragrawal.bookstore.service;

import com.soumyaragrawal.bookstore.dto.SigninRequest;
import com.soumyaragrawal.bookstore.dto.SigninResponse;
import com.soumyaragrawal.bookstore.dto.SignupRequest;
import com.soumyaragrawal.bookstore.entity.User;
import com.soumyaragrawal.bookstore.repository.UserRepo;
import com.soumyaragrawal.bookstore.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
//@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthUtil authUtil;

    public void signup(SignupRequest signUpDto){
        if(signUpDto.getUsername()==null || signUpDto.getUsername().equals("")){
            System.out.println(1);
            throw new IllegalArgumentException();
        }
        if(signUpDto.getPassword()==null || signUpDto.getPassword().equals("")){
            System.out.println(2);
            throw new IllegalArgumentException();
        }
        User user=userRepo.findByUsername(signUpDto.getUsername()).orElse(null);
        System.out.println(3);
        if(user!=null) throw new IllegalArgumentException();

        User newUser= new User(signUpDto.getUsername(),passwordEncoder.encode(signUpDto.getPassword()));
        userRepo.save(newUser);


    }

    public SigninResponse signin(SigninRequest signInDto){
        System.out.println(2);
        Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(signInDto.getUsername(),signInDto.getPassword()));
        System.out.println(3);
      User user=  (User) authentication.getPrincipal();
        System.out.println(4);
      String jwt=authUtil.generateAccessToken(user);
        System.out.println(5);
      return new SigninResponse(jwt);
    }

}
