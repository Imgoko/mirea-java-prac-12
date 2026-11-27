package ru.mirea.pr12;

public class Task1_TriangularSequence {
    // Вывод монотонной последовательности 1, 2, 2, 3, 3, 3...
    public static void printSequence(int n, int current, int count) {
        if (n == 0) return;
        if (count > 0) {
            System.out.print(current + " ");
            printSequence(n - 1, current, count - 1);
        } else {
            printSequence(n, current + 1, current + 1);
        }
    }

    public static void main(String[] args) {
        System.out.print("Задание 1: ");
        printSequence(10, 1, 1); // Ожидается: 1 2 2 3 3 3 4 4 4 4
        System.out.println();
    }
}