import java.util.*;

public class CollectionsGroupTask {
public static void main(String[] args) {
List<String> studentList = new ArrayList<>(Arrays.asList("Олег", "Нина", "Игорь", "Нина", "Артем"));
System.out.println("Список студентов: " + studentList);

Set<String> uniqueStudents = new HashSet<>(studentList);
System.out.println("Уникальные студенты: " + uniqueStudents);

Map<String, Integer> gradesMap = new HashMap<>();
Random random = new Random();
for (String name : uniqueStudents) {
gradesMap.put(name, random.nextInt(100) + 1);
}

System.out.println("Итоговые баллы:");
gradesMap.forEach((name, score) -> System.out.println(name + ": " + score));
}
}