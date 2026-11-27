package ru.mirea.pr12;

public class Task8_Palindrome {
    public static boolean isPalindrome(String s) {
        if (s.length() <= 1) {
            return true;
        }
        if (s.charAt(0) != s.charAt(s.length() - 1)) {
            return false;
        }
        return isPalindrome(s.substring(1, s.length() - 1));
    }

    public static void main(String[] args) {
        System.out.print("Задание 8: 'radar' - ");
        System.out.println(isPalindrome("radar") ? "YES" : "NO");

        System.out.print("Задание 8: 'hello' - ");
        System.out.println(isPalindrome("hello") ? "YES" : "NO");
    }
}