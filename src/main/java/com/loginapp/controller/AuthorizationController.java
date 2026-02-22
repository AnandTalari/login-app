package com.loginapp.controller;

import com.loginapp.dto.LoginRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

/**
 * REST controller for user authorization.
 * Validates login credentials and returns 200 if authorized, 401 if not.
 */
@RestController
@RequestMapping("/api")
public class AuthorizationController {

    private static final String AUTHORIZED_PASSWORD = "admin135";

    /**
     * Authorizes a user based on the provided login credentials.
     * Returns 200 OK if the password is "admin135", otherwise 401 Unauthorized.
     *
     * @param request login credentials (username and password)
     * @return 200 with success message if authorized, 401 if unauthorized
     */
    @PostMapping("/authorize")
    public ResponseEntity<String> authorize(@Valid @RequestBody LoginRequest request) {
        if (AUTHORIZED_PASSWORD.equals(request.getPassword())) {
            return ResponseEntity.ok("Authorized");
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
    }
}
