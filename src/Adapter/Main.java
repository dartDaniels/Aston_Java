package Adapter;

public class Main {
    public static void main(String[] args) {
        LegacyPrinter legacyPrinter = new LegacyPrinter();
        ModernPrinter printer = new AdapterPrinter(legacyPrinter);

        printer.printNew();
    }
}
