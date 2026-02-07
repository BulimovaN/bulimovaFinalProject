package com.example.bulimovaFinalProject.exception;

public class TaskDeleteAccessDeniedException extends RuntimeException {


    public TaskDeleteAccessDeniedException() {
        super(ErrorMessage.DELETE_ACCESS_DENIED.getMessage());
    }
}
