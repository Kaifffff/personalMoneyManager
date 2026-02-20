package com.TechBulls.PersonalMoneyManager.security;


import lombok.*;

@Getter
@RequiredArgsConstructor
public enum PermissionType {
    USER_READ("user:read"),
    USER_WRITE("user:write");

    private final String permission;

}
