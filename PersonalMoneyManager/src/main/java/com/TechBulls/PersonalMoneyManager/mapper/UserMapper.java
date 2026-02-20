package com.TechBulls.PersonalMoneyManager.mapper;

import com.TechBulls.PersonalMoneyManager.Entity.User;
import com.TechBulls.PersonalMoneyManager.dto.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserResponse toResponse(User user){
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
