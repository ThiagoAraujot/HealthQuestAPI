package com.thiago.fiap.healthquest.infrastructure.exceptions;

import com.thiago.fiap.healthquest.dto.error.ErrorResponseDto;
import com.thiago.fiap.healthquest.dto.error.FieldErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // =====================================================================
    // 400 - Bean Validation (@Valid)
    // =====================================================================
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidationException(MethodArgumentNotValidException ex) {

        List<FieldErrorResponseDto> fieldErrors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> FieldErrorResponseDto.builder()
                        .field(err.getField())
                        .message(err.getDefaultMessage())
                        .build()
                )
                .toList();

        ErrorResponseDto error = ErrorResponseDto.builder()
                .status(400)
                .messsage("Validation failed")
                .fieldErrors(fieldErrors)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }


    // =====================================================================
    // 404 - Mission not found
    // =====================================================================
    @ExceptionHandler(MissionNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleMissionNotFound(MissionNotFoundException ex) {

        ErrorResponseDto error = ErrorResponseDto.builder()
                .status(404)
                .messsage(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }


    // =====================================================================
    // 404 - UserMission not found
    // =====================================================================
    @ExceptionHandler(UserMissionNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleUserMissionNotFound(UserMissionNotFoundException ex) {

        ErrorResponseDto error = ErrorResponseDto.builder()
                .status(404)
                .messsage(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }


    // =====================================================================
    // 404 - UserProgress not found
    // =====================================================================
    @ExceptionHandler(UserProgressNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleUserProgressNotFound(UserProgressNotFoundException ex) {

        ErrorResponseDto error = ErrorResponseDto.builder()
                .status(404)
                .messsage(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }


    // =====================================================================
    // 404 - DailyQuestRule not found
    // =====================================================================
    @ExceptionHandler(DailyQuestRuleNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleQuestRuleNotFound(DailyQuestRuleNotFoundException ex) {

        ErrorResponseDto error = ErrorResponseDto.builder()
                .status(404)
                .messsage(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }


    // =====================================================================
    // 500 - ANY unexpected runtime error
    // =====================================================================
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponseDto> handleGeneric(RuntimeException ex) {

        ErrorResponseDto error = ErrorResponseDto.builder()
                .status(500)
                .messsage(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
