import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {

        //Create the JSON file verifying if it already exists
        File tasks = new File("tasks.json"); // Create File object
        if (tasks.createNewFile()) {           // Try to create the file
            System.out.println("File created: " + tasks.getName());
        }

        TaskOrganiser taskOrganiser = new TaskOrganiser();

        //Takes first as the command for action
        String command = args[0];

        //Options of actions verifying command validation
        switch (command){
            case("add") -> taskOrganiser.addTask(args[1]);
            case("list") -> taskOrganiser.listTask(args.length==1?"":args[1]);
            case("update") -> taskOrganiser.updateTask(args[1], args[2]);
            case("delete") -> taskOrganiser.deleteTask(args[1]);
            case("mark-in-progress") -> taskOrganiser.markInProgress(args[1]);
            case("mark-done") -> taskOrganiser.markDone(args[1]);
            default -> System.out.println("Command list: add, list, update, delete, mark-in-progress, mark-done");
        }
    }

    private static void list(File tasks) throws IOException {
        if (tasks.length() == 0) {
            System.out.println("JSON archive is empty");
        } else {
            String content = Files.readString(tasks.toPath());
            System.out.println("Content: " + content);
        }
    }

    private static void add(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java Main add <description>");
        } else {
            String description = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
            System.out.println("Tarefa adicionada: " + description);
        }
    }

    public static void update(String[] args){

    }

    public static void delete(String[] args){

    }

    public static void markInProgress(String[] args){

    }

    public static void markDone(String[] args){

    }
}