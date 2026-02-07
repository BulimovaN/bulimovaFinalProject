package com.example.bulimovaFinalProject.exception;

public class DeadlineRequiredException extends RuntimeException {

    public DeadlineRequiredException() {
        super(ErrorMessage.DEADLINE_REQUIRED.getMessage());
    }
}
