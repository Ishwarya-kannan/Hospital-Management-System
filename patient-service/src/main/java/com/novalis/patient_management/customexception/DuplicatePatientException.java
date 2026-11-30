
package com.novalis.patient_management.customexception;

public class DuplicatePatientException extends RuntimeException {

    public DuplicatePatientException(String email) {
        super("Patient already exists with email : " + email);
    }

}