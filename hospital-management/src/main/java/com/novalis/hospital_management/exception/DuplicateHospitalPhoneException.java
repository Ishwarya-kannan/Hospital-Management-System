package com.novalis.hospital_management.exception;

public class DuplicateHospitalPhoneException extends RuntimeException {

    public DuplicateHospitalPhoneException(String phone) {
        super("Hospital Phone already exists : " + phone);
    }

}