package com.thiago.fiap.healthquest.dto.userMission;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record UserMissionRequestDto (

    Long userId,

    Long missionId,

    LocalDate date
) {}
