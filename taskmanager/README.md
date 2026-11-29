# Task Manager (MVC + Builder, Adapter, Observer, Strategy)
Compile: mkdir out && javac -d out $(find src -name '*.java')
Run:     java -cp out Main

The task list can be displayed sorted by priority (highest first), due date
(earliest first, tasks without a due date last), or title (case-insensitive)
using menu options 5, 6, and 7. Each ordering is implemented as a separate
strategy and does not change the stored task order.

Use menu option 2 to complete a task. Menu option 3 deletes a task.
