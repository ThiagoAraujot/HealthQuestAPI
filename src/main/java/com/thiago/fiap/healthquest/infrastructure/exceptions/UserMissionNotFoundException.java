package com.thiago.fiap.healthquest.infrastructure.exceptions;

public class UserMissionNotFoundException extends RuntimeException {
    public UserMissionNotFoundException() {
        super("UserMission not found!");
    }
}