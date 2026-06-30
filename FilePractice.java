import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class FilePractice {
public static void main(String[] args) {
String fileName = "students.txt";

List<String> studentNames = Arrays.asList("Иван", "Мария", "Дмитрий", "Анна");

try (FileWriter writer = new FileWriter(fileName)) {
for (String name : studentNames) {
writer.write(name + System.lineSeparator());
}
System.out.println("Файл успешно записан.");
} catch (IOException e) {
System.err.println("Ошибка при записи файла: " + e.getMessage());
}

try {
List<String> lines = Files.readAllLines(Paths.get(fileName));
System.out.println("Список имен из файла:");
lines.forEach(System.out::println);
} catch (IOException e) {
System.err.println("Ошибка при чтении файла: " + e.getMessage());
}
}
}