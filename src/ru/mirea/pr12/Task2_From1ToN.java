package ru.mirea.pr12;

public class Task2_From1ToN {
    public static void print1ToN(int n) {
        if (n > 0) {
            print1ToN(n - 1);
            System.out.print(n + " ");
        }
    }

    public static void main(String[] args) {
        System.out.print("Задание 2: ");
        print1ToN(5); // Ожидается: 1 2 3 4 5
        System.out.println();
    }
}