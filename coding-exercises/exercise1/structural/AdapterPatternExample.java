package structural;

// Legacy Printer (Adaptee)
class LegacyPrinter {
    public void printDocument(String text) {
        System.out.println("Legacy Printer: " + text);
    }
}

// Modern Printer Interface (Target)
interface ModernPrinter {
    void print(String text);
}

// Adapter
class PrinterAdapter implements ModernPrinter {
    private LegacyPrinter legacyPrinter;

    public PrinterAdapter(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void print(String text) {
        legacyPrinter.printDocument(text);
    }
}

public class AdapterPatternExample {
    public static void main(String[] args) {
        LegacyPrinter legacyPrinter = new LegacyPrinter();
        ModernPrinter adapter = new PrinterAdapter(legacyPrinter);

        adapter.print("Hello World");
    }
}