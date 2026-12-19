package Adapter;

public class AdapterPrinter implements ModernPrinter {
    private final LegacyPrinter printer;

    public AdapterPrinter(LegacyPrinter printer) {
        this.printer = printer;
    }

    @Override
    public void printNew() {
        printer.printOld();
    }
}
