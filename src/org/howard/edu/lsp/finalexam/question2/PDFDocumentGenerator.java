package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete creator responsible for creating PDF documents.
 */
public class PDFDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a PDF document.
     *
     * @return a new PDF document
     */
    @Override
    protected Document createDocument() {
        return new PDFDocument();
    }
}
