package external;

import java.io.*;

/** Simulates a third-party library we cannot modify (the "Adaptee"). Its interface differs from TaskExporter.
 *  (For the lab it writes plain text; in a real project this would be e.g. iText or PDFBox.) */
public class ExternalPdfWriter {
    private PrintWriter out;
    public void openDocument(String file) throws IOException { out = new PrintWriter(new FileWriter(file)); }
    public void writeLine(String text) { out.println(text); }
    public void closeDocument() { out.close(); }
}
