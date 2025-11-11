package com.thiago.fiap.healthquest.infrastructure.exceptions;

public class UserProgressNotFoundException extends RuntimeException {
    public UserProgressNotFoundException() {
        super("UserProgress not found!");
    }
}