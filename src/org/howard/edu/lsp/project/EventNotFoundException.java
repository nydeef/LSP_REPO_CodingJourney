package org.howard.edu.lsp.project;

/**
 * Thrown when a requested event does not exist.
 */
public class EventNotFoundException extends RuntimeException {

    /**
     * Constructs an event not found exception.
     *
     * @param message description of the error
     */
    public EventNotFoundException(String message) {
        super(message);
    }
}
