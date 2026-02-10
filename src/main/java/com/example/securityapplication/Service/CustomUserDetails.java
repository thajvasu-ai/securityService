package com.example.securityapplication.Service;

import com.example.securityapplication.Entity.EntUserLoginDetails;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {

    private String username;
    private String password;
    private Collection<? extends GrantedAuthority> roles;

    public CustomUserDetails(EntUserLoginDetails user) {

        this.username=user.getUsername();
        System.out.println("CustomUserDetails user: " + user.getUsername());

        this.password=user.getPassword();
        System.out.println("CustomUserDetails password: " + user.getPassword());
        System.out.println("CustomUserDetails roles: " + user.getRoles());

        this.roles=user.getRoles().split(",").length==0? java.util.Collections.emptyList() :
                java.util.Arrays.stream(user.getRoles().split(","))
                        .map(String::trim) // remove spaces
                        .map(role -> role.startsWith("ROLE_") ? role : "ROLE_" + role)
                        .map(org.springframework.security.core.authority.SimpleGrantedAuthority::new)
                        .toList();



    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
