package org.example.oop;

public class BankAccount {
    String owner;
    int balance;

    public BankAccount(String owner, int balance) {
        this.owner = owner;
        this.balance = balance;
    }

    void deposit(int amount) {
        if(amount <= 0) {
            System.out.println("Неверная сумма");
        }
        else {
            balance += amount;
        }
    }

    boolean withdraw(int amount) {
        if(amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
