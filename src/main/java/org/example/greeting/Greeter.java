package org.example.greeting;

import java.util.Scanner;

public class Greeter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String name = in.nextLine();
        System.out.println(greet(name));
    }

    static String greet(String name) {
        return "Привет, " + name + "!";
    }
}
