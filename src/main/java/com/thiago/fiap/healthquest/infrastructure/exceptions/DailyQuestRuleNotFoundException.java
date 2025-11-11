package com.thiago.fiap.healthquest.infrastructure.exceptions;

public class DailyQuestRuleNotFoundException extends RuntimeException {
    public DailyQuestRuleNotFoundException() {
        super("DailyQuestRule not found!");
    }
}