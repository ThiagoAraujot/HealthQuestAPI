package com.thiago.fiap.healthquest.mapper;

import com.thiago.fiap.healthquest.domain.mission.Mission;
import com.thiago.fiap.healthquest.dto.mission.MissionRequestDto;
import com.thiago.fiap.healthquest.dto.mission.MissionResponseDto;
import org.springframework.stereotype.Component;

@Component
public class MissionMapper {

    public MissionResponseDto toResponse(Mission mission) {
        if (mission == null) return null;

        return MissionResponseDto.builder()
                .id(mission.getId())
                .title(mission.getTitle())
                .description(mission.getDescription())
                .category(mission.getCategory())
                .targetValue(mission.getTargetValue())
                .unit(mission.getUnit())
                .defaultPoints(mission.getDefaultPoints())
                .build();
    }

    public Mission toEntity(MissionRequestDto dto) {
        if (dto == null) return null;

        return Mission.builder().title(dto.title())
                .description(dto.description())
                .category(dto.category())
                .targetValue(dto.targetValue())
                .unit(dto.unit())
                .defaultPoints(dto.defaultPoints())
                .build();
    }
}
