package com.thiago.fiap.healthquest.mapper;

import com.thiago.fiap.healthquest.domain.userProgress.UserProgress;
import com.thiago.fiap.healthquest.dto.userProgress.UserProgressRequestDto;
import com.thiago.fiap.healthquest.dto.userProgress.UserProgressResponseDto;
import org.springframework.stereotype.Component;

@Component
public class UserProgressMapper {

    public UserProgressResponseDto toResponse(UserProgress entity) {
        if (entity == null) return null;

        return UserProgressResponseDto.builder()
                .id(entity.getId())
                .userId(entity.getUserId())
                .totalPoints(entity.getTotalPoints())
                .level(entity.getLevel())
                .build();
    }

    public UserProgress toEntity(UserProgressRequestDto dto) {
        if (dto == null) return null;

        return UserProgress.builder()
                .totalPoints(dto.totalPoints())
                .level(dto.level())
                .build();
    }
}
