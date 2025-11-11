package com.thiago.fiap.healthquest.dto.mission;

import com.thiago.fiap.healthquest.domain.mission.MissionCategory;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record MissionResponseDto (
    Long id,
    String title,
    String description,
    MissionCategory category,
    Integer targetValue,
    String unit,
    Integer defaultPoints,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}