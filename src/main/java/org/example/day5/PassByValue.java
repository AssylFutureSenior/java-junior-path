package org.example.day5;

public class PassByValue {
    public static void main(String[] args) {
        int number = 5;
        int[] numbers = {5, 6, 7};
        System.out.println("До: number = " + number + ", numbers[0] = " + numbers[0]);

        changeNumber(number);
        changeArray(numbers);
        System.out.println("После: number = " + number + ", numbers[0] = " + numbers[0]);

        replaceArray(numbers);
        System.out.println("После replace: numbers[0] = " + numbers[0]);
    }

    static void changeNumber(int x) {
        x = 100;
    }

    static void changeArray(int[] arr) {
        arr[0] = 100;
    }

    static void replaceArray(int[] arr) {
        arr = new int[]{777, 888};
        arr[0] = 999;
    }
}
