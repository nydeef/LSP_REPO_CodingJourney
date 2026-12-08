package org.howard.edu.lsp.finalexam.question2;

/**
 * Abstract creator that generates documents using the
 * Factory Method pattern and records successful generation
 * through the shared document registry.
 */
public abstract class DocumentGenerator {

    private final DocumentRegistry registry =
            DocumentRegistry.getInstance();

    /**
     * Factory method implemented by concrete generators.
     *
     * @return the document created by the generator
     */
    protected abstract Document createDocument();

    /**
     * Creates and generates a document, then records
     * its successful generation.
     *
     * @return the document generation message
     */
    public final String generate() {
        Document document = createDocument();
        String result = document.generate();
        registry.recordDocument();
        return result;
    }

    /**
     * Returns the shared application-wide document count.
     *
     * @return the number of generated documents
     */
    public int getDocumentCount() {
        return registry.getDocumentCount();
    }
}
