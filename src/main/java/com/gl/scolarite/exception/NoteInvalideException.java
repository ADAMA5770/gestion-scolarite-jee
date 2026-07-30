package com.gl.scolarite.exception;

import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class NoteInvalideException extends Exception {

    public NoteInvalideException(String message) {
        super(message);
    }
}
