package org.example.day3;

import java.util.Scanner;

public class ArrayStats {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Сколько будет чисел?");
        int n = in.nextInt();
        if (n <= 0) {
            System.out.println("Количество должно быть больше нуля");
            return;
        }
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Введи число: " + (i + 1));
            arr[i] = in.nextInt();
        }

        int max = arr[0];
        int min = arr[0];
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        System.out.println("Максимальное значение: " + max);
        System.out.println("Минимальное значение: " + min);
        System.out.println("Сумма значений: " + sum);
        double average = (double) sum / n;
        System.out.println("Среднее значение: " + average);
    }
}
