package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete creator responsible for creating Word documents.
 */
public class WordDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a Word document.
     *
     * @return a new Word document
     */
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}
