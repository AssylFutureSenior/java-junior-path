package org.example.oop;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Задача 3 ---");
        Student s1 = new Student("Assyl", 23, 4.5);
        Student s2 = new Student("Bolat", 23, 4.5);
        Student s3 = new Student("Nurik", 20, 4.5);
        System.out.println(s1.id);
        System.out.println(s2.id);
        System.out.println(s3.id);
        System.out.println(Student.count);
    }
}
