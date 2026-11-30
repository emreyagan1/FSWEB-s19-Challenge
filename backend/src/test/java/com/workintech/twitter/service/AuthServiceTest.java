package com.workintech.twitter.service;

import com.workintech.twitter.dto.ChangePasswordRequest;
import com.workintech.twitter.dto.RegisterRequest;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.BadRequestException;
import com.workintech.twitter.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {
    @Mock UserRepository users;
    @Mock PasswordEncoder encoder;
    @Mock AuthenticationManager manager;
    @InjectMocks AuthService service;

    @Test
    void registerEncodesPassword() {
        when(users.existsByEmail("a@b.com")).thenReturn(false);
        when(users.existsByDisplayName("emre")).thenReturn(false);
        when(encoder.encode("password123")).thenReturn("hashed");
        when(users.save(any())).thenAnswer(i -> {
            User u = i.getArgument(0);
            u.setId(7L);
            return u;
        });

        var result = service.register(new RegisterRequest("emre", "a@b.com", "password123"));

        assertEquals(7L, result.id());
        verify(encoder).encode("password123");
    }

    @Test
    void registerRejectsExistingEmail() {
        when(users.existsByEmail("a@b.com")).thenReturn(true);

        assertThrows(BadRequestException.class,
                () -> service.register(new RegisterRequest("emre", "a@b.com", "password123")));
        verify(users, never()).save(any());
    }

    @Test
    void changePasswordEncodesAndSavesNewPassword() {
        User user = new User();
        user.setId(7L);
        user.setDisplayName("emre");
        user.setEmail("a@b.com");
        user.setPassword("old-hash");

        when(encoder.matches("old-password", "old-hash")).thenReturn(true);
        when(encoder.matches("new-password", "old-hash")).thenReturn(false);
        when(encoder.encode("new-password")).thenReturn("new-hash");
        when(users.save(user)).thenReturn(user);

        var result = service.changePassword(
                user, new ChangePasswordRequest("old-password", "new-password")
        );

        assertEquals("new-hash", user.getPassword());
        assertEquals("Password updated successfully", result.message());
        verify(users).save(user);
    }

    @Test
    void changePasswordRejectsIncorrectCurrentPassword() {
        User user = new User();
        user.setPassword("old-hash");
        when(encoder.matches("wrong-password", "old-hash")).thenReturn(false);

        assertThrows(BadRequestException.class, () -> service.changePassword(
                user, new ChangePasswordRequest("wrong-password", "new-password")
        ));
        verify(users, never()).save(any());
    }
}
