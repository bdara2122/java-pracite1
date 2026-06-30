public class Main {
public static void main(String[] args) {
int[] array = {10, 25, 7, 42, 18};

System.out.println("Элементы массива:");
for (int i = 0; i < array.length; i++) {
System.out.print(array[i] + " ");
}
System.out.println();

int sum = 0;
for (int num : array) {
sum += num;
}
System.out.println("Сумма элементов: " + sum);

int max = array[0];
for (int i = 1; i < array.length; i++) {
if (array[i] > max) {
max = array[i];
}
}
System.out.println("Максимальное значение: " + max);

boolean contains42 = false;
for (int num : array) {
if (num == 42) {
contains42 = true;
break;
}
}
System.out.println("Содержит ли массив число 42? " + contains42);
}
}