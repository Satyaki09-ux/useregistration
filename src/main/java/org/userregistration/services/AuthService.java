package org.userregistration.services;

import org.userregistration.dtos.JwtResponse;
import org.userregistration.dtos.LoginRequest;

public interface AuthService {
    JwtResponse authenticate(LoginRequest loginRequest);
}