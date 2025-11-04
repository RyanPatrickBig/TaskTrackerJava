import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TaskOrganiser {
    private static final Path FILE_PATH = Paths.get("tasks.json");
    private List<Task> taskList = new ArrayList<>();

    public List<Task> loadTasks() {
        Task loadingTask = new Task();
        try {
            String content = Files.readString(FILE_PATH).trim();

            if (content.startsWith("[") && content.endsWith("]")) {
                content = content.substring(1, content.length() - 1).trim();

                // separa os objetos JSON por "},{" (funciona pra formato simples)
                String[] tasks = content.split("\\},\\s*\\{");

                for (String task : tasks) {
                    task = task.replace("{", "").replace("}", "");
                    String[] lines = task.split(",");
                    for (String line : lines){
                        String[] items = line.split(": ");
                        String item = items[1].replaceAll("\"", "").replace("\n","");
                        String desc = items[0].replaceAll("\"", "").replace("\n","").replaceAll("\\s+", "");
                        if (desc.equals("id")) loadingTask.setId(Integer.parseInt(item));
                        if (desc.equals("status")) loadingTask.setStatus(Status.valueOf(item.toUpperCase()));
                        if (desc.equals("description")) loadingTask.setDescription(item);
                        if (desc.equals("createdAt")) loadingTask.setCreatedAt(LocalDateTime.parse(item.trim()));
                        if (desc.equals("updatedAt")){
                            loadingTask.setUpdatedAt(item.equals("null  ")?null:LocalDateTime.parse(item.trim()));
                            taskList.add(loadingTask);
                            loadingTask = new Task();
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return taskList;
    }

    public void saveTasks(List<Task> tasks) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < tasks.size(); i++) {
            sb.append(tasks.get(i).toString("formatted"));
            if (i < tasks.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]");
        try {
            Files.writeString(FILE_PATH, sb.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addTask(String description){
        taskList = loadTasks();
        LocalDateTime createdAt = LocalDateTime.now();
        Task task = new Task(taskList.size() + 1, description, Status.TODO, createdAt, null);
        taskList.add(task);
        System.out.printf("Task added successfully (ID: %s)\n",taskList.size());
        saveTasks(taskList);
    }

    public void listTask(String filter){
        taskList = loadTasks();
        switch (filter){
            case("done") -> System.out.println(filterStatus(Status.DONE));
            case("todo") -> System.out.println(filterStatus(Status.TODO));
            case("in-progress") -> System.out.println(filterStatus(Status.IN_PROGRESS));
            default -> System.out.println(taskList+" LISTA TODA");
        }
    }

    public void updateTask(String id, String description){
        taskList = loadTasks();
        int intId = Integer.parseInt(id);
        for(int i=0; i<taskList.size(); i++) {
            Task task = taskList.get(i);
            if (task != null) {
                if (task.getId()==intId){
                    task.setDescription(description);
                    task.setUpdatedAt(LocalDateTime.now());
                }
            } else {
                System.out.println("Object at index " + i + " is null.");
            }
        }
        saveTasks(taskList);
    }

    public void deleteTask(String id) {
        taskList = loadTasks();
        int intId = Integer.parseInt(id);
        for(int i=0; i<taskList.size(); i++) {
            Task task = taskList.get(i);
            if (task != null) {
                if (task.getId()==intId){
                    taskList.remove(i);
                }
            } else {
                System.out.println("Object at index " + i + " is null.");
            }
        }
        saveTasks(taskList);
    }

    public void markInProgress(String id) {
        taskList = loadTasks();
        int intId = Integer.parseInt(id);
        for(int i=0; i<taskList.size(); i++) {
            Task task = taskList.get(i);
            if (task != null) {
                if (task.getId() == intId) {
                    task.setStatus(Status.IN_PROGRESS);
                }
            } else {
                System.out.println("Object at index " + i + " is null.");
            }
        }
        saveTasks(taskList);
    }

    public void markDone(String id) {
        taskList = loadTasks();
        int intId = Integer.parseInt(id);
        for(int i=0; i<taskList.size(); i++) {
            Task task = taskList.get(i);
            if (task != null) {
                if (task.getId() == intId) {
                    task.setStatus(Status.DONE);
                }
            } else {
                System.out.println("Object at index " + i + " is null.");
            }
        }
        saveTasks(taskList);
    }

    public List<Task> filterStatus(Status status){
        List<Task> filteredList = new ArrayList<>();
        for(int i=0; i<taskList.size(); i++) {
            Task task = taskList.get(i);
            if (task != null) {
                if (task.getStatus().equals(status)) {
                    filteredList.add(task);
                }
            } else {
                System.out.println("Object at index " + i + " is null.");
            }
        }
        return filteredList;
    }
}
