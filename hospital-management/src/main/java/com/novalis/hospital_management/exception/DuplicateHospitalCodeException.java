package com.novalis.hospital_management.exception;

public class DuplicateHospitalCodeException extends RuntimeException {

    public DuplicateHospitalCodeException(String hospitalCode) {
        super("Hospital code already exists: " + hospitalCode);
    }
}