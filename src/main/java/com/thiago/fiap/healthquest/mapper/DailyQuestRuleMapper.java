package com.thiago.fiap.healthquest.mapper;

import com.thiago.fiap.healthquest.domain.dailyQuestGenerationRule.DailyQuestGenerationRule;
import com.thiago.fiap.healthquest.dto.dailyQuestRule.DailyQuestRuleRequestDto;
import com.thiago.fiap.healthquest.dto.dailyQuestRule.DailyQuestRuleResponseDto;
import org.springframework.stereotype.Component;

@Component
public class DailyQuestRuleMapper {

    public DailyQuestRuleResponseDto toResponse(DailyQuestGenerationRule rule) {
        if (rule == null) return null;

        return DailyQuestRuleResponseDto.builder()
                .id(rule.getId())
                .category(rule.getCategory())
                .defaultTargetValue(rule.getDefaultTargetValue())
                .defaultPoints(rule.getDefaultPoints())
                .active(rule.getActive())
                .build();
    }

    public DailyQuestGenerationRule toEntity(DailyQuestRuleRequestDto dto) {
        if (dto == null) return null;

        return DailyQuestGenerationRule.builder()
                .category(dto.category())
                .defaultTargetValue(dto.defaultTargetValue())
                .defaultPoints(dto.defaultPoints())
                .active(dto.active())
                .build();
    }
}
