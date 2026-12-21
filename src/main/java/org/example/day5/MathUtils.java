package org.example.day5;

public class MathUtils {
    public static void main(String[] args) {
        System.out.println(max(1, 2));
        System.out.println(max(-2, -5));
        System.out.println(isEven(3));
        System.out.println(isEven(4));
        System.out.println(average(new int[]{1, 2, 3, 4, 6}));
        System.out.println(average(new int[]{1, 2, 3,}));
        System.out.println(average(new int[]{}));
    }

    static int max(int a, int b) {
        if (a >= b) {
            return a;
        }
        return b;
    }

    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    static double average(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return (double) sum / arr.length;
    }

}
