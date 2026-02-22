package com.loginapp.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.loginapp.dto.LoginRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthorizationController.class)
class AuthorizationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void authorize_WhenPasswordIsAdmin135_Returns200() throws Exception {
        LoginRequest request = new LoginRequest("admin", "admin135");
        mockMvc.perform(post("/api/authorize")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("Authorized"));
    }

    @Test
    void authorize_WhenPasswordIsWrong_Returns401() throws Exception {
        LoginRequest request = new LoginRequest("admin", "wrongpassword");
        mockMvc.perform(post("/api/authorize")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized())
                .andExpect(content().string("Unauthorized"));
    }

    @Test
    void authorize_WhenPasswordEmpty_Returns400() throws Exception {
        LoginRequest request = new LoginRequest("admin", "");
        mockMvc.perform(post("/api/authorize")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}
