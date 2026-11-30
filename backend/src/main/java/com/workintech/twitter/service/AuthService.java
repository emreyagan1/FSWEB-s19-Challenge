package com.workintech.twitter.service;

import com.workintech.twitter.dto.*;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.BadRequestException;
import com.workintech.twitter.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager manager;

    @Transactional
    public AuthResponse register(RegisterRequest r) {
        String email = r.email().toLowerCase();
        if (users.existsByEmail(email)) {
            throw new BadRequestException("Email is already registered");
        }
        if (users.existsByDisplayName(r.username())) {
            throw new BadRequestException("Username is already taken");
        }

        User u = new User();
        u.setDisplayName(r.username());
        u.setEmail(email);
        u.setPassword(encoder.encode(r.password()));
        u = users.save(u);
        return new AuthResponse(u.getId(), u.getDisplayName(), u.getEmail(), "Registration successful");
    }

    public AuthResponse login(LoginRequest r) {
        String email = r.email().toLowerCase();
        manager.authenticate(new UsernamePasswordAuthenticationToken(email, r.password()));
        User u = users.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("Invalid email or password"));
        return new AuthResponse(u.getId(), u.getDisplayName(), u.getEmail(), "Login successful");
    }

    @Transactional
    public AuthResponse changePassword(User user, ChangePasswordRequest request) {
        if (!encoder.matches(request.currentPassword(), user.getPassword())) {
            throw new BadRequestException("Current password is incorrect");
        }
        if (encoder.matches(request.newPassword(), user.getPassword())) {
            throw new BadRequestException("New password must be different from the current password");
        }

        user.setPassword(encoder.encode(request.newPassword()));
        users.save(user);
        return new AuthResponse(user.getId(), user.getDisplayName(), user.getEmail(), "Password updated successfully");
    }
}
