package org.howard.edu.lsp.project;

/**
 * Thrown when an invalid operation is attempted
 * on a university event.
 */
public class InvalidEventOperationException
        extends RuntimeException {

    /**
     * Constructs an invalid event operation exception.
     *
     * @param message description of the error
     */
    public InvalidEventOperationException(String message) {
        super(message);
    }
}