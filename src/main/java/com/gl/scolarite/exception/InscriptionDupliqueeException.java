package com.gl.scolarite.exception;

import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class InscriptionDupliqueeException extends Exception {

    public InscriptionDupliqueeException(String message) {
        super(message);
    }
}
