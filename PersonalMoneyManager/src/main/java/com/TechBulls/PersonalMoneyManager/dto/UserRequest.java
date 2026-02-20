package com.TechBulls.PersonalMoneyManager.dto;

import com.TechBulls.PersonalMoneyManager.enums.Role;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequest {
    @Email(message = "Email Should Be Valid Formate")
    private String email;
    @NotBlank(message = "Password Is Required")
    @Size(min = 6 , max = 8 , message = "Password must be 6-8 Character")
    private String password;
    private Set<Role> role = new HashSet<>();
}
