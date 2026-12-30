package org.example.oop;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Задача 2 ---");
        BankAccount b1 = new BankAccount("Assyl", 1000);
        b1.deposit(500);
        System.out.println(b1.withdraw(200));
        System.out.println(b1.withdraw(5000));
        b1.deposit(-100);
        System.out.println("Баланс: " + b1.balance);
    }
}
