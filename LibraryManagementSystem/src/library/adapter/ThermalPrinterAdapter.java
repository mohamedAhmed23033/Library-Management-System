package library.adapter;

import library.logger.Logger;

/**
 * Pattern 5/5 - Adapter Pattern (Adapter):
 * Adapts ReceiptPrinter.printReceipt() to LegacyThermalPrinter.outputRawSlip().
 */
public class ThermalPrinterAdapter implements ReceiptPrinter {

    private final LegacyThermalPrinter legacyPrinter;

    public ThermalPrinterAdapter(LegacyThermalPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public String printReceipt(String receiptDetails) {
        Logger.getInstance().log("ThermalPrinterAdapter: Translating receipt to legacy thermal printer.");
        return legacyPrinter.outputRawSlip("LIBRARY TRANSACTION RECEIPT", receiptDetails);
    }
}
