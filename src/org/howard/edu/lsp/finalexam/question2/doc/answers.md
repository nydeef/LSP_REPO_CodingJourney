# Question 2 - Object-Oriented Design and Refactoring

## Part C - Design Explanation and Justification

### Pattern Identification

The two design patterns used in my implementation are the Factory Method pattern and the Singleton pattern.

The Factory Method pattern is implemented through the abstract DocumentGenerator class, which defines the createDocument() factory method. PDFDocumentGenerator, WordDocumentGenerator, and TextDocumentGenerator override this method to create their respective document objects.

The Document interface provides a common abstraction for PDFDocument, WordDocument, and TextDocument. This allows the DocumentGenerator class to generate documents through polymorphism without knowing their concrete types.

The Singleton pattern is implemented in the DocumentRegistry class. Its constructor is private, and a private static final instance is created within the class. The public getInstance() method returns this same instance whenever it is requested.

### Design Justification

I selected the Factory Method pattern because the original implementation relied on conditional statements to determine which document type to generate. The refactored implementation separates document creation from document generation and assigns each concrete creator responsibility for its own document type.

This improves maintainability, reduces coupling, and supports the Open-Closed Principle. New document formats can be introduced without modifying existing creator implementations.

I selected the Singleton pattern because the original implementation created a separate DocumentRegistry for each generator. This prevented the application from maintaining a consistent document count. The Singleton ensures that every generator uses the same registry.

### How the Patterns Work Together

The DocumentGenerator class uses the Factory Method pattern to create a document through createDocument(). It then invokes the document's generate() method through the Document interface.

After successful generation, the generator calls recordDocument() on the shared DocumentRegistry instance. Because recording occurs after generation, an exception during document creation or generation does not increment the count.

The Factory Method pattern provides flexibility in document creation, while the Singleton pattern maintains consistent application-wide state.

## Part D - Requirements Evolution

If Howard University introduces HTML and CSV document formats, the following changes would be necessary:

1. Create HTMLDocument.java implementing the Document interface and its generate() method.

2. Create CSVDocument.java implementing the Document interface and its generate() method.

3. Create HTMLDocumentGenerator.java extending DocumentGenerator and overriding createDocument() to return an HTMLDocument.

4. Create CSVDocumentGenerator.java extending DocumentGenerator and overriding createDocument() to return a CSVDocument.

5. Update client code that needs to generate HTML or CSV documents to use the appropriate new concrete generator.

The existing Document interface, DocumentGenerator class, DocumentRegistry class, and existing concrete document and generator classes would remain unchanged.

The new generators would automatically use the same DocumentRegistry instance through their inherited DocumentGenerator functionality.

Additional JUnit tests could verify the new document generation messages and confirm that HTML and CSV generation increment the same application-wide count.
