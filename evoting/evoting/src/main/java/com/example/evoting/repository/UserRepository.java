package com.example.evoting.repository;

import com.example.evoting.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByVoterId(String voterId);
    Optional<User> findByAadharNumber(String aadharNumber);
    boolean existsByUsername(String username);
    boolean existsByVoterId(String voterId);
    boolean existsByAadharNumber(String aadharNumber);
    Optional<User> findByUsernameAndPassword(String username, String password);
}