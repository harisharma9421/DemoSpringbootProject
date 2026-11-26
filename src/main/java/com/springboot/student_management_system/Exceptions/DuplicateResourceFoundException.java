package com.springboot.student_management_system.Exceptions;

public class DuplicateResourceFoundException extends RuntimeException {
    public DuplicateResourceFoundException(String message){
        super(message);
    }

    public DuplicateResourceFoundException(String message, Throwable exception){
        super(message, exception);
    }
}
