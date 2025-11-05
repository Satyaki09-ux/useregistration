package org.userregistration.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.userregistration.dtos.JwtResponse;
import org.userregistration.dtos.LoginRequest;
import org.userregistration.services.AuthService;
@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request){
        JwtResponse jwt = authService.authenticate(request);
        return ResponseEntity.ok(jwt);
    }
}
