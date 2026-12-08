package org.howard.edu.lsp.project;

/**
 * Thrown when a requested attendee does not exist.
 */
public class AttendeeNotFoundException extends RuntimeException {

    /**
     * Constructs an attendee not found exception.
     *
     * @param message description of the error
     */
    public AttendeeNotFoundException(String message) {
        super(message);
    }
}