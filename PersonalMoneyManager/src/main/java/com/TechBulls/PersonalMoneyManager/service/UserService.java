package com.TechBulls.PersonalMoneyManager.service;

import com.TechBulls.PersonalMoneyManager.dto.LoginResponse;
import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.UserRequest;
import com.TechBulls.PersonalMoneyManager.dto.UserResponse;
import com.TechBulls.PersonalMoneyManager.exception.UserNotFoundException;
import com.TechBulls.PersonalMoneyManager.mapper.UserMapper;
import com.TechBulls.PersonalMoneyManager.repository.UserRepository;
import com.TechBulls.PersonalMoneyManager.security.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final PasswordEncoder passwordEncoder;


    public UserResponse register(UserRequest userRequest) {
        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new UserNotFoundException("User Already Exist");
        }

            User user = userRepository.save(
                    User.builder()
                            .email(userRequest.getEmail())
                            .password(passwordEncoder.encode(userRequest.getPassword()))
                            .role(userRequest.getRole())
                            .build()
            );

            return userMapper.toResponse(user);

    }

    public LoginResponse login(UserRequest userRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(userRequest.getEmail() , userRequest.getPassword())
        );
        User user = (User) authentication.getPrincipal();

        assert user != null;
        String token = authUtil.generateAccessToken(user);
        String email = user.getEmail();
        return new LoginResponse(user.getId(), token , email);
    }


    public String logOut() {
        return "LogOut Successful";
    }

    public UserResponse getCurrentUser(Long userId) {

        User user = userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException("Current User Not Found"));
        return userMapper.toResponse(user);

    }

    public List<UserResponse> getAllUser() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(
                        userMapper::toResponse
                ).toList();
    }


}
