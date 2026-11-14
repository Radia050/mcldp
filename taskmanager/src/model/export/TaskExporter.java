package model.export;

import model.Task;
import java.io.IOException;
import java.util.List;

/** The "Target" interface expected by the model. */
public interface TaskExporter {
    void export(List<Task> tasks, String path) throws IOException;
}
