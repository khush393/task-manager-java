import java.util.*;

class Task {
    int id;
    String name;
    int priority;

    Task(int id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }
}

public class TaskManager {
    static ArrayList<Task> taskList = new ArrayList<>();

    public static void addTask(int id, String name, int priority) {
        taskList.add(new Task(id, name, priority));
    }

    public static void showTasks() {
        for (Task t : taskList) {
            System.out.println(t.id + " " + t.name + " " + t.priority);
        }
    }

    public static void main(String[] args) {
        addTask(1, "Study DSA", 5);
        addTask(2, "Do Assignment", 3);
        addTask(3, "Workout", 4);

        showTasks();
    }
}