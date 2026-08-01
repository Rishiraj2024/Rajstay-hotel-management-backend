package com.luxurystay.hotel.service.impl;

import com.luxurystay.hotel.dto.AuthRequest;
import com.luxurystay.hotel.dto.JwtResponse;
import com.luxurystay.hotel.dto.RegisterRequest;
import com.luxurystay.hotel.entity.ERole;
import com.luxurystay.hotel.entity.Role;
import com.luxurystay.hotel.entity.User;
import com.luxurystay.hotel.exception.BadRequestException;
import com.luxurystay.hotel.repository.RoleRepository;
import com.luxurystay.hotel.repository.UserRepository;
import com.luxurystay.hotel.security.JwtUtils;
import com.luxurystay.hotel.security.UserDetailsImpl;
import com.luxurystay.hotel.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public JwtResponse authenticateUser(AuthRequest authRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        return new JwtResponse(jwt,
                userDetails.getId(),
                userDetails.getUsername(),
                userDetails.getFirstName(),
                userDetails.getLastName(),
                roles);
    }

    @Override
    @Transactional
    public String registerUser(RegisterRequest registerRequest) {
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new BadRequestException("Error: Email is already in use!");
        }

        User user = new User();
        user.setFirstName(registerRequest.getFirstName());
        user.setLastName(registerRequest.getLastName());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(encoder.encode(registerRequest.getPassword()));
        user.setPhone(registerRequest.getPhone());
        user.setAddress(registerRequest.getAddress());
        user.setIsActive(true);

        String strRole = registerRequest.getRole();
        Role role;

        if (strRole == null || strRole.trim().isEmpty()) {
            role = roleRepository.findByName(ERole.ROLE_CUSTOMER)
                    .orElseGet(() -> roleRepository.save(new Role(ERole.ROLE_CUSTOMER)));
        } else {
            switch (strRole.toUpperCase()) {
                case "ADMIN":
                    role = roleRepository.findByName(ERole.ROLE_ADMIN)
                            .orElseGet(() -> roleRepository.save(new Role(ERole.ROLE_ADMIN)));
                    break;
                case "STAFF":
                    role = roleRepository.findByName(ERole.ROLE_STAFF)
                            .orElseGet(() -> roleRepository.save(new Role(ERole.ROLE_STAFF)));
                    break;
                default:
                    role = roleRepository.findByName(ERole.ROLE_CUSTOMER)
                            .orElseGet(() -> roleRepository.save(new Role(ERole.ROLE_CUSTOMER)));
            }
        }

        user.setRole(role);
        userRepository.save(user);

        return "User registered successfully!";
    }
}
