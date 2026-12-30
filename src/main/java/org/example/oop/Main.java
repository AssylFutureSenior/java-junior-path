package org.example.oop;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Задача 4 ---");
        Student[] students = {
                new Student("Assyl", 23, 4.3),
                new Student("Nurik", 20, 4.5),
                new Student("Uali", 23, 4.6),
                new Student("Bolat", 23, 4.4)
        };
        findBest(students).introduce();
    }

    static Student findBest(Student[] students) {
        Student best = students[0];
        for (int i = 0; i < students.length; i++) {
            if (students[i].averageGrade > best.averageGrade) {
                best = students[i];
            }
        }
        return best;
    }
}
