import java.util.ArrayList;
import java.util.Collections;


public class ToDoList {
    public static void main(String[] args) {
        
        ArrayList<String> tasks = new ArrayList<>();

        
        tasks.add("Купить продукты");
        tasks.add("Сделать домашнее задание");
        tasks.add("Позвонить другу");
        tasks.add("Помыть руки"); // для пункта 5

        
        System.out.println("Список задач:");
        for (String task : tasks) {
            System.out.println("- " + task);
        }

        
        if (tasks.size() > 1) {
            tasks.remove(1);
            System.out.println("\nПосле удаления второй задачи:");
            for (String task : tasks) {
                System.out.println("- " + task);
            }
        }

        
        String searchTask = "Помыть руки";
        if (tasks.contains(searchTask)) {
            System.out.println("\nЗадача \"" + searchTask + "\" найдена в списке.");
        } else {
            System.out.println("\nЗадача \"" + searchTask + "\" не найдена.");
        }

        
        Collections.sort(tasks);
        System.out.println("\nСписок после сортировки по алфавиту:");
        for (String task : tasks) {
            System.out.println("- " + task);
        }
    }
}
