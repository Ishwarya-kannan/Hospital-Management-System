package com.novalis.hospital_management.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.stream.Collectors;
import java.util.HashMap;
import java.util.Map;

import com.novalis.hospital_management.exception.DuplicateHospitalCodeException;
import com.novalis.hospital_management.exception.DuplicateHospitalEmailException;
import com.novalis.hospital_management.exception.DuplicateHospitalPhoneException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HospitalNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleHospitalNotFound(HospitalNotFoundException ex) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", 404);
        response.put("message", ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(MethodArgumentNotValidException ex) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", 400);

        response.put("errors",
                ex.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .collect(Collectors.toMap(
                                error -> error.getField(),
                                error -> error.getDefaultMessage()
                        )));

        return ResponseEntity.badRequest().body(response);
    }
    @ExceptionHandler(DuplicateHospitalCodeException.class)
    public ResponseEntity<Map<String, Object>> handleDuplicateHospitalCode(DuplicateHospitalCodeException ex) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", 409);
        response.put("message", ex.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
    @ExceptionHandler(DuplicateHospitalEmailException.class)
    public ResponseEntity<Map<String,Object>> handleDuplicateEmail(DuplicateHospitalEmailException ex){

        Map<String,Object> response=new HashMap<>();

        response.put("status",409);
        response.put("message",ex.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);

    }

    @ExceptionHandler(DuplicateHospitalPhoneException.class)
    public ResponseEntity<Map<String,Object>> handleDuplicatePhone(DuplicateHospitalPhoneException ex){

        Map<String,Object> response=new HashMap<>();

        response.put("status",409);
        response.put("message",ex.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);

    }
}