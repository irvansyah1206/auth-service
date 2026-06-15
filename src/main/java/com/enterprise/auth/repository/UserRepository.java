package com.enterprise.auth.repository;

import com.enterprise.auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA secara otomatis membuat query berdasarkan nama method ini
    Optional<User> findByUsername(String username);

    // Mengecek apakah user sudah ada saat registrasi
    boolean existsByUsername(String username);
}
