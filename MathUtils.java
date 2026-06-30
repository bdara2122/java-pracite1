/**
 * Набор математических методов для работы с числами.
 */
public class MathUtils {

    /**
     * Возвращает сумму двух чисел.
     * @param a первое слагаемое
     * @param b второе слагаемое
     * @return сумма a и b
     */
    public static int sum(int a, int b) {
        return a + b;
    }

    /**
     * Перегруженный метод: возвращает сумму трёх чисел.
     * @param a первое слагаемое
     * @param b второе слагаемое
     * @param c третье слагаемое
     * @return сумма a, b и c
     */
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    /**
     * Проверяет, является ли число чётным.
     * @param number проверяемое число
     * @return true, если число чётное, иначе false
     */
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    /**
     * Выводит переданное сообщение на экран.
     * @param message текст для вывода
     */
    public static void printMessage(String message) {
        System.out.println(message);
    }

    /**
     * Демонстрация работы всех методов.
     */
    public static void main(String[] args) {
        // Вызов sum для двух чисел
        int result1 = sum(10, 5);
        System.out.println("Сумма 10 и 5 = " + result1);

        // Вызов sum для трёх чисел
        int result2 = sum(10, 5, 3);
        System.out.println("Сумма 10, 5 и 3 = " + result2);

        // Проверка чётности
        int number = 8;
        boolean even = isEven(number);
        System.out.println("Число " + number + " чётное? " + even);

        // Вывод сообщения
        printMessage("Работа методов завершена.");
    }
}
