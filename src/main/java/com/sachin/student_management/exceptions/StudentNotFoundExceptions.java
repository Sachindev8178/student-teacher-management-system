package com.sachin.student_management.exceptions;

public class StudentNotFoundExceptions extends RuntimeException {
    public StudentNotFoundExceptions(String message) {
        super(message);
    }
}
