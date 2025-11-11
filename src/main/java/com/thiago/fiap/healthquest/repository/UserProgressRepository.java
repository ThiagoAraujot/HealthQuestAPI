package com.thiago.fiap.healthquest.repository;

import com.thiago.fiap.healthquest.domain.userProgress.UserProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserProgressRepository extends JpaRepository<UserProgress, Long> {

    Optional<UserProgress> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
}
