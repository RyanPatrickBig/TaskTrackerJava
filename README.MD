# Task Tracker CLI

A simple command-line task board tracker in **Java**.  
You can add, update, delete, list, and mark the status of your tasks.  
All tasks are stored in a local **JSON file** for persistence.

Project URL: [https://roadmap.sh/projects/task-tracker](https://roadmap.sh/projects/task-tracker)

---

## Requirements
- Java 17 or higher
- Git

---

## Installation (Windows)

```bash
git clone https://github.com/yourusername/TaskTrackerCLI.git
cd TaskTrackerCLI
javac -d bin src/*.java
```

To run:
```bash
java -cp bin Main <command> [arguments]
```

*(No installation needed — just compile and run the commands directly.)*

---

## Run Examples

### Add a new task
```bash
java -cp bin Main add "Buy cotton swabs"
# Output: Task added successfully (ID: 1)
```

### Update or delete tasks
```bash
java -cp bin Main update 1 "Buy cotton swabs and snacks"
java -cp bin Main delete 1
```

### Mark a task as in progress or done
```bash
java -cp bin Main mark-in-progress 1
java -cp bin Main mark-done 1
```

### List all tasks
```bash
java -cp bin Main list
```

### List tasks by status
```bash
java -cp bin Main list done
java -cp bin Main list todo
java -cp bin Main list in-progress
```

---

## Code Overview

### Class: `Task`
```java
public class Task {
    private int id;
    private String description;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
```
### Class: `Status`
```java
public enum Status {
    TODO, IN_PROGRESS, DONE
}
```

### Main Methods

| Method | Description |
|--------|--------------|
| `addTask(String description)` | Adds a new task and saves it in `tasks.json`. |
| `updateTask(int id, String description)` | Updates a task’s description by ID. |
| `deleteTask(int id)` | Deletes a task by ID. |
| `listTask(String filter)` | Lists all tasks, or filters them by status. |
| `markTask(int id, Status status)` | Changes the status of a task (todo, in-progress, done). |
| `loadTasks()` | Reads tasks from the JSON file. |
| `saveTasks(List<Task> tasks)` | Saves all tasks to the JSON file. |

---

## Example JSON Format
```json
[
  {
    "id": 1,
    "description": "Daily walk in the park",
    "status": "TODO",
    "createdAt": "2025-11-04T13:20:00",
    "updatedAt": null
  }
]
```

---

## License
This project is open source and free to use for learning purposes.
