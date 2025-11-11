package com.thiago.fiap.healthquest.dto.mission;

import com.thiago.fiap.healthquest.domain.mission.MissionCategory;
import lombok.Builder;

@Builder
public record MissionRequestDto (
    String title,
    String description,
    MissionCategory category,
    Integer targetValue,
    String unit,
    Integer defaultPoints
) {}
