package com.springboot.student_management_system.Exceptions;

import com.springboot.student_management_system.Payload.APIResponse;
import com.springboot.student_management_system.Payload.ErrorResponse;
import jakarta.persistence.OptimisticLockException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<APIResponse<Object>> handleStudentNotFoundException(StudentNotFoundException exception, HttpServletRequest request){
        APIResponse<Object> errorResponse = new APIResponse<>(
                LocalDateTime.now(),
                false,
                HttpStatus.NOT_FOUND.value(),
                exception.getMessage(),
                null
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<APIResponse<Object>> handleDuplicateEmailException(DuplicateEmailException exception, HttpServletRequest request){
        APIResponse errorResponse = new APIResponse<>(
                LocalDateTime.now(),
                false,
                HttpStatus.CONFLICT.value(),
                exception.getMessage(),
                exception
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIResponse<Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception, HttpServletRequest request){
        Map<String,String> errors = new HashMap<>();
        exception.getBindingResult()
                .getFieldErrors()
                .forEach(FieldError -> {
                    errors.put(FieldError.getField(), FieldError.getDefaultMessage());
                });
        APIResponse<Object> errorResponse = new APIResponse<>(
                LocalDateTime.now(),
                false,
                HttpStatus.BAD_REQUEST.value(),
                "Validation failed",
                errors
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIResponse<Object>>handleResourceNotFoundException(ResourceNotFoundException exception, HttpServletRequest request){
        APIResponse<Object> errorResponse = new APIResponse<>(
                LocalDateTime.now(),
                false,
                HttpStatus.NOT_FOUND.value(),
                "Resource Not Found",
                exception
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DuplicateResourceFoundException.class)
    public ResponseEntity<APIResponse<Object>>handleDuplicateResourceFoundException(DuplicateResourceFoundException exception, HttpServletRequest request){
        APIResponse<Object> errorResponse = new APIResponse<>(
                LocalDateTime.now(),
                false,
                HttpStatus.CONFLICT.value(),
                "Duplicate Resource Found",
                exception
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(EmailNotFoundException.class)
    public ResponseEntity<APIResponse<Object>>handleEmailNotFoundException(EmailNotFoundException exception, HttpServletRequest request){
        APIResponse<Object>errorResponse = new APIResponse<>(
                LocalDateTime.now(),
                false,
                HttpStatus.NOT_FOUND.value(),
                "Email not found",
                exception
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
    public ResponseEntity<APIResponse<Object>>handleOptimisticLockException(OptimisticLockException exception, HttpServletRequest request){
        APIResponse<Object>errorResponse = new APIResponse<>(
                LocalDateTime.now(),
                false,
                HttpStatus.CONTINUE.value(),
                "Student was already updated by another user",
                exception
        );
        return new ResponseEntity<>(errorResponse,HttpStatus.CONFLICT);
    }
}
