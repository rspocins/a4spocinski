package edu.spocinski.music_api.exceptions;

public class AlreadyExistsException extends RuntimeException {
    public AlreadyExistsException(String message) {

        super(message);
    }
}
