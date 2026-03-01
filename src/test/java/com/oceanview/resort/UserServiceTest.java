package com.oceanview.resort;

import com.oceanview.resort.entity.User;
import com.oceanview.resort.repository.UserRepository;
import com.oceanview.resort.service.UserService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    /*@Test
    void testSaveUser_Success() {
        User user = new User();
        user.setUsername("testUser");
        user.setPassword("password123");
        user.setRole("ROLE_USER");
        // User does NOT exist
        when(userRepository.findByUsername("testUser"))
                .thenReturn(Optional.empty());
        // Save returns user
        when(userRepository.save(any(User.class)))
                .thenReturn(user);
        User savedUser = userService.saveUser(user);
        assertNotNull(savedUser);
        assertEquals("testUser", savedUser.getUsername());
        assertEquals("ROLE_USER", savedUser.getRole());
        verify(userRepository, times(1)).save(user);
    }

    @Test
    void testSaveUser_UserAlreadyExists() {
        User user = new User();
        user.setUsername("testUser");
        user.setPassword("password123");
        user.setRole("ROLE_USER");
        // User EXISTS
        when(userRepository.findByUsername("testUser"))
                .thenReturn(Optional.of(user));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.saveUser(user)
        );
        assertEquals("Username already exists", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
    }*/
    
    @Test
    void testSaveUser_EmptyUsername() {

        User user = new User();
        user.setUsername("");   // Invalid
        user.setPassword("password123");
        user.setRole("ROLE_USER");

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.saveUser(user)
        );

        assertEquals("Username cannot be empty", exception.getMessage());

        verify(userRepository, never()).save(any(User.class));
    }
    
    @Test
    void testSaveUser_EmptyPassword() {

        User user = new User();
        user.setUsername("testUser");
        user.setPassword("");   // Invalid
        user.setRole("ROLE_USER");

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.saveUser(user)
        );

        assertEquals("Password cannot be empty", exception.getMessage());

        verify(userRepository, never()).save(any(User.class));
    }
}





