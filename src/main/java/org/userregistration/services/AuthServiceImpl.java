package org.userregistration.services;

import io.jsonwebtoken.Jwt;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.userregistration.dtos.JwtResponse;
import org.userregistration.dtos.LoginRequest;
import org.userregistration.repositories.ApplicantRepository;
import org.userregistration.security.JwtUtil;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private final AuthenticationManager authenticationManager;
    @Autowired
    private final JwtUtil jwtUtil;
    @Autowired
    private final ApplicantRepository applicantRepository;

    public AuthServiceImpl(AuthenticationManager authenticationManager, JwtUtil jwtUtil, ApplicantRepository applicantRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.applicantRepository = applicantRepository;
    }

    @Override
    public JwtResponse authenticate(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );

        // authentication.isAuthenticated() should be true if credentials are valid
        String token = jwtUtil.generateToken(authentication);
        return new JwtResponse(token, "Bearer");
    }
}
