package org.howard.edu.lsp.project;

/**
 * Thrown when an identifier already exists in the system.
 */
public class DuplicateIdException extends RuntimeException {

    /**
     * Constructs a duplicate identifier exception.
     *
     * @param message description of the error
     */
    public DuplicateIdException(String message) {
        super(message);
    }
}