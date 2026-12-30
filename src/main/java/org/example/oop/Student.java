package org.example.oop;

public class Student {
    static int count = 0;
    int id;
    String name;
    int age;
    double averageGrade;

    public Student(String name, int age, double averageGrade) {
        this.name = name;
        this.age = age;
        this.averageGrade = averageGrade;
        count++;
        id = count;
    }

    void introduce() {
        System.out.println("Я " + name + ", мне " + age + ", средний балл " + averageGrade);
    }

    boolean isExcellent() {
        return averageGrade >= 4.5;
    }
}
