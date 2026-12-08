package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete creator responsible for creating Text documents.
 */
public class TextDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a Text document.
     *
     * @return a new Text document
     */
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}
