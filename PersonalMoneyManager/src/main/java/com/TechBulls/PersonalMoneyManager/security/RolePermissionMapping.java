package com.TechBulls.PersonalMoneyManager.security;

import com.TechBulls.PersonalMoneyManager.enums.Role;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.TechBulls.PersonalMoneyManager.enums.Role.*;
import static com.TechBulls.PersonalMoneyManager.security.PermissionType.*;

public class RolePermissionMapping {
    private static final Map<Role , Set<PermissionType>> map = Map.of(
            USER , Set.of(USER_READ , USER_WRITE)
    );

    public static Set<SimpleGrantedAuthority> getAuthoritiesForRole(Set<Role> role) {
        return map.get(role).stream()
                .map(permission -> new SimpleGrantedAuthority(permission.getPermission()))
                .collect(Collectors.toSet());
    }
}
