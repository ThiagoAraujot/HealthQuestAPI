package com.thiago.fiap.healthquest.mapper;

import com.thiago.fiap.healthquest.domain.mission.Mission;
import com.thiago.fiap.healthquest.domain.userMission.UserMission;
import com.thiago.fiap.healthquest.dto.userMission.UserMissionRequestDto;
import com.thiago.fiap.healthquest.dto.userMission.UserMissionResponseDto;
import org.springframework.stereotype.Component;

@Component
public class UserMissionMapper {

    public UserMissionResponseDto toResponse(UserMission userMission, boolean includeMissionDetails) {
        if (userMission == null) return null;

        UserMissionResponseDto.UserMissionResponseDtoBuilder builder =
                UserMissionResponseDto.builder()
                        .id(userMission.getId())
                        .userId(userMission.getUserId())
                        .status(userMission.getStatus())
                        .date(userMission.getDate())
                        .earnedPoints(userMission.getEarnedPoints())
                        .completedAt(userMission.getCompletedAt());

        if (includeMissionDetails && userMission.getMission() != null) {
            Mission mission = userMission.getMission();

            builder.missionId(mission.getId())
                    .missionTitle(mission.getTitle())
                    .missionDescription(mission.getDescription())
                    .missionTargetValue(mission.getTargetValue())
                    .missionUnit(mission.getUnit());
        }

        return builder.build();
    }

    public UserMission toEntity(UserMissionRequestDto dto) {
        if (dto == null) return null;

        return UserMission.builder()
                .userId(dto.userId())
                .date(dto.date())
                .status(null) // service decidirá status padrão
                .build();
    }
}
