package com.securityDemo.SecurityExample.api;

import com.securityDemo.SecurityExample.Config.jwt.AuthenticationService;
import com.securityDemo.SecurityExample.dto.UserAuthRequest;
import com.securityDemo.SecurityExample.dto.UserResponse;
import com.securityDemo.SecurityExample.dto.UserSaveRequest;
import com.securityDemo.SecurityExample.entities.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AuthController {

    private final AuthenticationService authenticationService;

    public AuthController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/save")
    public ResponseEntity<UserResponse> save(@RequestBody UserSaveRequest userSaveRequest){

        return ResponseEntity.ok(authenticationService.save(userSaveRequest));

    }

    @PostMapping("/auth")
    public ResponseEntity<UserResponse> auth(@RequestBody UserAuthRequest userAuthRequest){

        return ResponseEntity.ok(authenticationService.auth(userAuthRequest));

    }

}
