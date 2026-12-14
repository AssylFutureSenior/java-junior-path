package org.example.day3;

import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();
        int secret = random.nextInt(100) + 1;
        System.out.println("Я загадал число от 1 до 100. Угадай!");
        int num;
        int count = 0;
        do {
            System.out.print("Твой вариант: ");
            num = in.nextInt();
            if (num > secret) {
                System.out.println("Меньше");
            } else if (num < secret) {
                System.out.println("Больше");
            }
            count++;
        } while (num != secret);
        System.out.printf("Угадал за %d попытки%n", count);
    }
}
