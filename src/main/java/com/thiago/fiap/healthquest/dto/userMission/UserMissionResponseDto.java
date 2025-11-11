package com.thiago.fiap.healthquest.dto.userMission;

import com.thiago.fiap.healthquest.domain.userMission.MissionStatus;
import lombok.Builder;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record UserMissionResponseDto (

    Long id,
    Long userId,

    Long missionId,
    String missionTitle,
    String missionDescription,
    Integer missionTargetValue,
    String missionUnit,

    LocalDate date,
    MissionStatus status,

    Integer earnedPoints,
    LocalDateTime completedAt,

    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
