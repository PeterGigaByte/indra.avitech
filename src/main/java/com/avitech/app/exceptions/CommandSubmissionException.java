package com.avitech.app.exceptions;

public class CommandSubmissionException extends RuntimeException {

    public CommandSubmissionException(String message, Throwable cause) {
        super(message, cause);
    }

}
