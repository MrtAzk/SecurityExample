package com.securityDemo.SecurityExample.Config.jwt;

import com.securityDemo.SecurityExample.dao.UserRepo;
import com.securityDemo.SecurityExample.dto.UserAuthRequest;
import com.securityDemo.SecurityExample.dto.UserResponse;
import com.securityDemo.SecurityExample.dto.UserSaveRequest;
import com.securityDemo.SecurityExample.entities.Role;
import com.securityDemo.SecurityExample.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {


    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public UserResponse save(UserSaveRequest userSaveRequest) {


        User user=User.builder().name(userSaveRequest.getName()).password(passwordEncoder.encode(userSaveRequest.getPassword())).role(Role.USER).build();
        userRepo.save(user);



        var token=jwtService.generateToken(user);
        return UserResponse.builder().token(token).build();
    }

    public UserResponse auth(UserAuthRequest userAuthRequest) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userAuthRequest.getName(),userAuthRequest.getPassword()));
        User user=userRepo.findByName(userAuthRequest.getName()).orElseThrow();
        String token= jwtService.generateToken(user);
        return UserResponse.builder().token(token).build();
    }
}
