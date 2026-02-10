package com.example.securityapplication.Repository;

import com.example.securityapplication.Entity.EntUserLoginDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<EntUserLoginDetails,Long> {

     Optional<EntUserLoginDetails> findByUsername(String username);
}
