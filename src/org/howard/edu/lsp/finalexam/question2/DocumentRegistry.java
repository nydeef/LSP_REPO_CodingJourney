package org.howard.edu.lsp.finalexam.question2;

/**
 * Singleton registry that maintains the application-wide
 * count of successfully generated documents.
 */
public final class DocumentRegistry {

    private static final DocumentRegistry INSTANCE =
            new DocumentRegistry();

    private int documentCount = 0;

    /**
     * Prevents application code from creating additional
     * registry instances.
     */
    private DocumentRegistry() {
    }

    /**
     * Returns the shared registry instance.
     *
     * @return the singleton registry
     */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /**
     * Records one successfully generated document.
     */
    public synchronized void recordDocument() {
        documentCount++;
    }

    /**
     * Returns the application-wide document count.
     *
     * @return the number of generated documents
     */
    public synchronized int getDocumentCount() {
        return documentCount;
    }
}
