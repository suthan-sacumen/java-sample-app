package com.example.demo.controller;

import com.example.demo.model.UserProfile;
import com.example.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Retrieves the profile for the specified user ID.
     * SACUFORGE-FINDING: CWE-639 - Missing authorization check allows any authenticated user to access arbitrary profiles.
     */
    @GetMapping("/{userId}/profile")
    public ResponseEntity<UserProfile> getUserProfile(@PathVariable Long userId, Principal principal) {
        // SACUFORGE-FINDING: CWE-639
        UserProfile profile = userService.getUserProfile(userId);
        return ResponseEntity.ok(profile);
    }
}