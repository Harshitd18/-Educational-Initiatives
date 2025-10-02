package creational;

// Product interface
interface Document {
    void open();
    void close();
}

// Concrete Products
class WordDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening Word Document");
    }

    @Override
    public void close() {
        System.out.println("Closing Word Document");
    }
}

class PDFDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening PDF Document");
    }

    @Override
    public void close() {
        System.out.println("Closing PDF Document");
    }
}

// Creator abstract class
abstract class DocumentCreator {
    public abstract Document createDocument();

    public void newDocument() {
        Document doc = createDocument();
        doc.open();
        doc.close();
    }
}

// Concrete Creators
class WordDocumentCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new WordDocument();
    }
}

class PDFDocumentCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new PDFDocument();
    }
}

public class FactoryMethodPatternExample {
    public static void main(String[] args) {
        DocumentCreator wordCreator = new WordDocumentCreator();
        wordCreator.newDocument();

        DocumentCreator pdfCreator = new PDFDocumentCreator();
        pdfCreator.newDocument();
    }
}