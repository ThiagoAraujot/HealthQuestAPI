package com.thiago.fiap.healthquest.dto.userProgress;

import lombok.Builder;

@Builder
public record UserProgressResponseDto (

    Long id,
    Long userId,
    Integer totalPoints,
    Integer level
) {}
