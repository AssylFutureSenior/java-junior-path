package org.example.day5;

public class Factorial {
    static long factorialRecursive(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }
    static long factorialLoop(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    public static void main(String[] args) {
        int[] testNumbers = {0, 1, 5, 20, 21};

        System.out.println("=== Рекурсия ===");
        for (int n : testNumbers) {
            System.out.println("factorialRecursive(" + n + "): " + factorialRecursive(n));
        }

        System.out.println("\n=== Цикл for ===");
        for (int n : testNumbers) {
            System.out.println("factorialLoop(" + n + "): " + factorialLoop(n));
        }
    }
}
