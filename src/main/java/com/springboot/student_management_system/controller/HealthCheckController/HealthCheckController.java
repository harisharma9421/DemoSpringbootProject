package com.springboot.student_management_system.controller.HealthCheckController;

import com.springboot.student_management_system.Payload.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;

@Controller
public class HealthCheckController {
    @GetMapping("/hello")
    public ResponseEntity<APIResponse> sayHello(){
        String data = "Server running properly without error";
        APIResponse<String> response = new APIResponse<>(
                LocalDateTime.now(),
                true,
                HttpStatus.OK.value(),
                "Health check passed✅",
                data
        );
        return ResponseEntity.ok(response);
    }
}
