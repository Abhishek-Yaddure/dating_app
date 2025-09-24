package com.example.dating_app.repository;

import com.example.dating_app.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<Users, Long> {


    // Find user by provider + providerId (Google, GitHub, etc.)
    Optional<Users> findByProviderAndProviderId(String provider, String providerId);

    // Optional: find by email if you want to check by email instead
    Optional<Users> findByEmail(String email);
}
