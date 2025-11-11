package com.thiago.fiap.healthquest.dto.dailyQuestRule;

import com.thiago.fiap.healthquest.domain.mission.MissionCategory;
import lombok.*;

@Builder
public record DailyQuestRuleResponseDto (

    Long id,
    MissionCategory category,
    Integer defaultTargetValue,
    Integer defaultPoints,
    Boolean active
) {}
