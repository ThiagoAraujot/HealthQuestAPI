package com.thiago.fiap.healthquest.repository;

import com.thiago.fiap.healthquest.domain.userMission.MissionStatus;
import com.thiago.fiap.healthquest.domain.userMission.UserMission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface UserMissionRepository extends JpaRepository<UserMission, Long> {

    // Missões do usuário para um dia específico
    List<UserMission> findByUserIdAndDate(Long userId, LocalDate date);

    // Missões pendentes do usuário
    List<UserMission> findByUserIdAndStatus(Long userId, MissionStatus status);

    // Verificar se já existiam missões geradas no dia
    boolean existsByUserIdAndDate(Long userId, LocalDate date);

    // Buscar uma missão específica do usuário
    Optional<UserMission> findByIdAndUserId(Long id, Long userId);
}
