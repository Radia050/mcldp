package model.export;

import external.ExternalPdfWriter;
import model.Task;
import java.io.IOException;
import java.util.List;

/** STRUCTURAL pattern: Adapter. Makes ExternalPdfWriter usable through the TaskExporter interface. */
public class PdfExporterAdapter implements TaskExporter {
    private final ExternalPdfWriter writer = new ExternalPdfWriter();

    @Override
    public void export(List<Task> tasks, String path) throws IOException {
        writer.openDocument(path);
        writer.writeLine("=== TASK REPORT ===");
        for (Task t : tasks) writer.writeLine(t.toString());
        writer.closeDocument();
    }
}
