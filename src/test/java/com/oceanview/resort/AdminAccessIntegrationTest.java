package com.oceanview.resort;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AdminAccessIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testUserCannotAccessAdminPage() throws Exception {

        mockMvc.perform(get("/admin/add-user")
                .with(user("normalUser").roles("USER")))
                .andExpect(status().isForbidden());
    }

    @Test
    void testAdminCanAccessAdminPage() throws Exception {

        mockMvc.perform(get("/admin/add-user")
                .with(user("adminUser").roles("ADMIN")))
                .andExpect(status().isOk());
    }
}

