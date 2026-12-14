package org.example.day3;

public class PrimeNumbers {
    public static void main(String[] args) {
        int count = 0;
        for (int n = 2; n <= 100; n++) {
            boolean isPrime = true;
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(n + " ");
                count++;
            }
        }
        System.out.println("\nВсего простых чисел: " + count);
    }
}
