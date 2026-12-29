package org.example.oop;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Задача 0 ---");
        Phone a = new Phone("A", 100);
        Phone b = new Phone("B", 100);
        b.call();
        System.out.println(a.battery);

    }
}
