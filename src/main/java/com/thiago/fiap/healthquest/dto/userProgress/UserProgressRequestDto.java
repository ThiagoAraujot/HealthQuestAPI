package com.thiago.fiap.healthquest.dto.userProgress;

import lombok.Builder;

@Builder
public record UserProgressRequestDto (
    Integer totalPoints,
    Integer level
) {}
