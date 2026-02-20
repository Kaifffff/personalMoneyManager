package com.TechBulls.PersonalMoneyManager.controller;

import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.LoginResponse;
import com.TechBulls.PersonalMoneyManager.dto.UserRequest;
import com.TechBulls.PersonalMoneyManager.dto.UserResponse;
import com.TechBulls.PersonalMoneyManager.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRequest userRequest){
        return ResponseEntity.ok(userService.register(userRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody UserRequest userRequest){
        return ResponseEntity.ok(userService.login(userRequest));
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logOut(){
        return ResponseEntity.ok(userService.logOut());
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(Authentication authentication){
        User user = (User)authentication.getPrincipal();
        assert user != null;
        return ResponseEntity.ok(userService.getCurrentUser(user.getId()));
    }


}
