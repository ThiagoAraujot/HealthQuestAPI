package com.thiago.fiap.healthquest.dto.dailyQuestRule;

import com.thiago.fiap.healthquest.domain.mission.MissionCategory;
import lombok.Builder;

@Builder
public record DailyQuestRuleRequestDto (
        MissionCategory category,
        Integer defaultTargetValue,
        Integer defaultPoints,
        Boolean active
) {}
