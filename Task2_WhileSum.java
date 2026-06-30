public class Task2_WhileSum {
    public static void main(String[] args) {
        int i = 1;
        int sum = 0;

        while (i <= 100) {
            sum += i;
            i++;
        }

        System.out.println("Сумма чисел от 1 до 100 (цикл while): " + sum);
    }
}
