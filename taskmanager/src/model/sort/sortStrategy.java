package model.sort;

import model.Task;
import java.util.List;

public interface sortStrategy {
    List<Task> sort(List<Task> tasks);
}

