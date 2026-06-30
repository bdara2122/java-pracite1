public class MatrixAggregation {
public static void main(String[] args) {
int[][] matrix = {
{5, 10, 15},
{2, 4, 6},
{1, 3, 5}
};
int sum = 0;
for (int i = 0; i < matrix.length; i++) {
for (int j = 0; j < matrix[i].length; j++) {
sum += matrix[i][j];
}
}
System.out.println("Итоговая сумма всех элементов матрицы: " + sum);
}
}