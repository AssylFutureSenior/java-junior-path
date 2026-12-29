package org.example.oop;

public class Phone {
    String model;
    int battery;

    public Phone(String model, int battery) {
        this.model = model;
        this.battery = battery;
    }

    void call() {
        battery = battery - 10;
        System.out.println(
                model + ": " + battery);
    }

}
