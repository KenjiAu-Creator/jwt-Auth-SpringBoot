package com.ken.security.user;

import org.springframework.data.jpa.repository.JpaRepository;

// Jpa has built in methods like save, findAllById, etc...
public interface UserRepository extends JpaRepository <User, Integer> {

    Optional<User> findByEmail(String email);
}
