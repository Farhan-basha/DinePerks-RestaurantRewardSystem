// com.dineperks.exception.EmailAlreadyRegisteredException.java
package com.dineperks.exception;

public class EmailAlreadyRegisteredException extends RuntimeException {
    public EmailAlreadyRegisteredException(String message) {
        super(message);
    }
}
