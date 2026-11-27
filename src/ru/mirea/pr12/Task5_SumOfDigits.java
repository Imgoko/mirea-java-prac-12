package ru.mirea.pr12;

public class Task5_SumOfDigits {
    public static int sumDigits(int n) {
        if (n == 0) return 0;
        return (n % 10) + sumDigits(n / 10);
    }

    public static void main(String[] args) {
        System.out.println("Задание 5: Сумма цифр числа 12345 = " + sumDigits(12345)); // Ожидается: 15
    }
}