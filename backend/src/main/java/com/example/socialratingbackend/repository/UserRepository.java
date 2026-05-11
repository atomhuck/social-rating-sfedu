package com.example.socialratingbackend.repository;

import com.example.socialratingbackend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByLogin(String login);
    List<User> findTop10ByOrderByScoreDesc();
}
