package org.howard.edu.lsp.project;

/**
 * Thrown when a registration operation violates
 * the system's business rules.
 */
public class RegistrationException extends RuntimeException {

    /**
     * Constructs a registration exception.
     *
     * @param message description of the error
     */
    public RegistrationException(String message) {
        super(message);
    }
}
