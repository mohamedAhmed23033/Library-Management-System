package library.adapter;

/**
 * Pattern 5/5 - Adapter Pattern (Adaptee):
 * Existing legacy printer class with an incompatible method name (outputRawSlip).
 */
public class LegacyThermalPrinter {

    public String outputRawSlip(String header, String body) {
        return "------------------------------\n"
             + "   " + header + "\n"
             + "------------------------------\n"
             + body + "\n"
             + "------------------------------";
    }
}
