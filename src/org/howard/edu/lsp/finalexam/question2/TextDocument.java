package org.howard.edu.lsp.finalexam.question2;

/**
 * Represents a Text document.
 */
public class TextDocument implements Document {

    /**
     * Generates a Text document message.
     *
     * @return the Text generation message
     */
    @Override
    public String generate() {
        return "Generating Text document";
    }
}
