package model.sort;

import model.Task;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AlphabeticalSortStrategy implements sortStrategy {
    @Override
    public List<Task> sort(List<Task> tasks) {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator.comparing(Task::getTitle, String.CASE_INSENSITIVE_ORDER));
        return sorted;
    }
}
