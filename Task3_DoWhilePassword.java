import java.util.Scanner;

public class Task3_DoWhilePassword {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password;
        final String CORRECT_PASSWORD = "java123";

        System.out.println("Введите пароль (подсказка: java123):");

        do {
            System.out.print("Пароль: ");
            password = scanner.nextLine();

            if (!password.equals(CORRECT_PASSWORD)) {
                System.out.println("Неверный пароль, попробуйте снова.");
            }
        } while (!password.equals(CORRECT_PASSWORD));

        System.out.println("Пароль верный. Доступ разрешён.");
        scanner.close();
    }
}
