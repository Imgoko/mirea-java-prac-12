package ru.mirea.pr12;

public class Task3_FromAToB {
    public static void printAToB(int a, int b) {
        if (a == b) {
            System.out.print(a + " ");
            return;
        }
        System.out.print(a + " ");
        if (a < b) {
            printAToB(a + 1, b);
        } else {
            printAToB(a - 1, b);
        }
    }

    public static void main(String[] args) {
        System.out.print("Задание 3 (A < B): ");
        printAToB(2, 5); // Ожидается: 2 3 4 5
        
        System.out.print("\nЗадание 3 (A > B): ");
        printAToB(5, 2); // Ожидается: 5 4 3 2
        System.out.println();
    }
}