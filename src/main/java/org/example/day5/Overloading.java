package org.example.day5;

public class Overloading {
    public static void main(String[] args) {
        System.out.println(sum(1.5, 2.5));
        System.out.println(sum(1, 2, 3));
        System.out.println(sum(1.5, 2.5));
        System.out.println(sum(new int[]{1, 2, 3, 4, 5}));
    }

    static int sum(int a, int b) {
        return a + b;
    }

    static int sum(int a, int b, int c) {
        return a + b + c;
    }

    static double sum(double a, double b) {
        return a + b;
    }

    static int sum(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
}
