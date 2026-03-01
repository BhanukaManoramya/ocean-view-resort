package com.oceanview.resort;

import com.oceanview.resort.entity.User;
import com.oceanview.resort.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

@SpringBootTest
@AutoConfigureMockMvc
class LoginIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void setup() {

        userRepository.deleteAll();

        User user = new User();
        user.setUsername("testUser");
        user.setPassword(passwordEncoder.encode("password123"));
        user.setRole("ROLE_USER");

        userRepository.save(user);
    }

    @Test
    void testValidLogin() throws Exception {

        mockMvc.perform(post("/login")
                .with(csrf())   
                .param("username", "testUser")
                .param("password", "password123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));
    }

    @Test
    void testInvalidPassword() throws Exception {

        mockMvc.perform(post("/login")
                .with(csrf())  
                .param("username", "testUser")
                .param("password", "wrongPassword"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error"));
    }
}