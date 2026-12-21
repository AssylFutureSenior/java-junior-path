package org.example.day5;

public class Palindrome {
    public static void main(String[] args) {
        System.out.println("Kazak: " + isPalindrome("Kazak"));
        System.out.println("Java: " + isPalindrome("Java"));
        System.out.println("Shalash: " + isPalindrome("Шалаш"));
        System.out.println("A: " + isPalindrome("A"));
        System.out.println("Пустая строка: " + isPalindrome(""));
    }
    static boolean isPalindrome(String s) {
        s = s.toLowerCase();
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
