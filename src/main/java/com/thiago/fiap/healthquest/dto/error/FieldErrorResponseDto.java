package com.thiago.fiap.healthquest.dto.error;

import lombok.Builder;

@Builder
public record FieldErrorResponseDto (
        String field,
        String message
){

}