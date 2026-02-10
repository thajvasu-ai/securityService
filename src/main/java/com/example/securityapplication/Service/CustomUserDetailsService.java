package com.example.securityapplication.Service;

import com.example.securityapplication.Entity.EntUserLoginDetails;
import com.example.securityapplication.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Arrays;
import java.util.List;

public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException  {

            EntUserLoginDetails user = userRepo.findByUsername(username).orElseThrow(() ->
                    new UsernameNotFoundException("User not found: " + username));

        List<SimpleGrantedAuthority> authorities =
                Arrays.stream(user.getRoles().split(","))
                        .map(String::trim)
                        .map(role -> role.startsWith("ROLE_") ? role : "ROLE_" + role)
                        .map(SimpleGrantedAuthority::new)
                        .toList();

        System.out.println("=== AUTHORITIES LOADED FROM DB ===");
        authorities.forEach(a -> System.out.println(a.getAuthority()));
        System.out.println("================================");

        return new User(
                user.getUsername(),
                user.getPassword(),
                authorities
        );

            //UserDetails userDetails = new CustomUserDetails(user);
        // return  userDetails;
      //  return new CustomUserDetails(user);

    }
}
