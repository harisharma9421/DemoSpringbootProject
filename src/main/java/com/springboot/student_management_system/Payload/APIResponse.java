package com.springboot.student_management_system.Payload;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class APIResponse<T> {
    private LocalDateTime timestamp;
    private Boolean success;
    private int status;
    private String message;
    private T data;
}
