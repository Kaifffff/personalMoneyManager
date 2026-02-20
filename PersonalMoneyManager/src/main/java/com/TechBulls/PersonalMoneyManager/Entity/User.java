package com.TechBulls.PersonalMoneyManager.Entity;


import com.TechBulls.PersonalMoneyManager.enums.Role;
import com.TechBulls.PersonalMoneyManager.security.RolePermissionMapping;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.sql.Timestamp;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private String email;
    @Column(name = "password_hash" , nullable = false)
    private String password;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(value = EnumType.STRING)
    Set<Role> role = new HashSet<>();

    @CreationTimestamp
    private Timestamp createdAt;
    @UpdateTimestamp
    private Timestamp updatedAt;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Expense> expense;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Income> income;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Budget> budget;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<SavingsGoals> savingsGoals;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Investment> investment;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return role.stream()
                .map(
                        roles -> new SimpleGrantedAuthority("ROLE_"+roles.name())
                ).collect(Collectors.toSet());

//        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
//        role.forEach(
//                roles -> {
//                    Set<SimpleGrantedAuthority> permissions = RolePermissionMapping.getAuthoritiesForRole(role);
//                    authorities.addAll(permissions);
//                    authorities.add(new SimpleGrantedAuthority("ROLE_"+roles.name()));
//                }
//        );
//        return authorities;
    }

    @Override
    public String getUsername() {
        return getEmail();
    }
}
