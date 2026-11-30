package com.novalis.hospital_management.exception;

public class DuplicateHospitalEmailException extends RuntimeException {

    public DuplicateHospitalEmailException(String email) {
        super("Hospital Email already exists : " + email);
    }

}