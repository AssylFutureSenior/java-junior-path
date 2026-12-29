package org.example.oop;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Задача 1 ---");
        Student s1 = new Student("Assyl", 23, 4.5);
        Student s2 = new Student("Bolat", 23, 3.9);
        Student s3 = new Student("Dos", 20, 4.9);

        s1.introduce();
        System.out.println(s1.isExcellent());
        s2.introduce();
        System.out.println(s2.isExcellent());
        s3.introduce();
        System.out.println(s3.isExcellent());
    }
}
