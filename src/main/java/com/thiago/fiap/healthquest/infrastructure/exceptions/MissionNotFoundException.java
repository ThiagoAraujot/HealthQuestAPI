package com.thiago.fiap.healthquest.infrastructure.exceptions;

public class MissionNotFoundException extends RuntimeException {
    public MissionNotFoundException() {
        super("Mission not found!");
    }
}