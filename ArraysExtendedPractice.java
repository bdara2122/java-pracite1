import java.util.Random;

public class ArraysExtendedPractice {
public static void main(String[] args) {
int[] randomArray = new int[10];
Random rand = new Random();
System.out.print("Массив случайных чисел: ");
for (int i = 0; i < randomArray.length; i++) {
randomArray[i] = rand.nextInt(100);
System.out.print(randomArray[i] + " ");
}
int min = randomArray[0];
int max = randomArray[0];
for (int i = 1; i < randomArray.length; i++) {
if (randomArray[i] < min) min = randomArray[i];
if (randomArray[i] > max) max = randomArray[i];
}
System.out.println("\nМинимум: " + min + ", Максимум: " + max);

int size = 5;
int[][] identityMatrix = new int[size][size];
System.out.println("\nМатрица с диагональю:");
for (int i = 0; i < size; i++) {
for (int j = 0; j < size; j++) {
identityMatrix[i][j] = (i == j) ? 1 : 0;
System.out.print(identityMatrix[i][j] + " ");
}
System.out.println();
}

int rows = 5;
int[][] pascal = new int[rows][];
System.out.println("\nТреугольник Паскаля:");
for (int i = 0; i < rows; i++) {
pascal[i] = new int[i + 1];
pascal[i][0] = 1;
pascal[i][i] = 1;
for (int j = 1; j < i; j++) {
pascal[i][j] = pascal[i-1][j-1] + pascal[i-1][j];
}
for (int val : pascal[i]) System.out.print(val + " ");
System.out.println();
}
}
}