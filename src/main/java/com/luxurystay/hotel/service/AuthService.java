package com.luxurystay.hotel.service;

import com.luxurystay.hotel.dto.AuthRequest;
import com.luxurystay.hotel.dto.JwtResponse;
import com.luxurystay.hotel.dto.RegisterRequest;

public interface AuthService {
    JwtResponse authenticateUser(AuthRequest authRequest);
    String registerUser(RegisterRequest registerRequest);
}
