package com.springboot.student_management_system;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JUnitDemoTest {
    @Test
    void shouldReturnExpectedResult(){
        // Arrange
        Long expected = 5l;
        // Act
        Long actual = 5l;
        // Assert

        assertEquals(expected, actual);
    }
}
