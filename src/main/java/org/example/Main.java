package org.example;

import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    String Menu[] = {"1. Show All Students names.\n",
            "2. Show all Students grades in each subject.\n",
            "3. Search Student by name.\n",
            "4. Count Passed Students\n",
            "0. Exit"};
    Scanner scanner = new Scanner(System.in);
    Student students[] = new Student[5];
    int choosen;

    int displayMenu() {
        for (String item : Menu) {
            System.out.println(item);
        }
        int choosen = scanner.nextInt();
        scanner.nextLine();
        return choosen;
    }

    void enterStudentsData() {
        System.out.println("Please enter  5 students data");
        for (int i = 0; i < students.length; i++) {
            System.out.println("Please enter student " + (i + 1) + " Name");
            String studentName = scanner.nextLine();
            System.out.println("Please enter student " + (i + 1) + " Subject");
            String subject = scanner.nextLine();
            System.out.println("Please enter student " + (i + 1) + " Grade");
            double grade = scanner.nextDouble();
            scanner.nextLine();
            if (grade < 0 || grade > 100) {
                System.out.println("invalid grade");
                return;
            }
            students[i] = new Student(studentName, subject, grade);


        }

    }

    void showStudentsNames() {
        for (Student student : students) {
            System.out.println(student.name);
        }
    }

    void showStudentGradeWithSubject() {
        for (Student student : students) {
            System.out.println(student.name + " " + "got " + student.grade + " " + "in " + student.subject);
        }
    }

    Student searchStudentByName() {
        System.out.println("please enter student name");
        String name = scanner.nextLine();
        if (name.isEmpty()) return null;
        for (Student student : students) {
            if (student != null && student.name.trim().equalsIgnoreCase(name.trim())) {
                System.out.println(student.name + " " + "got " + student.grade + " " + "in " + student.subject);
                return student;
            }
            ;
        }
        return null;

    }

    int countPassedStudent() {
        int count = 0;
        for (Student student : students) {
            if ( student!=null&&student.grade >= 50) {
                count++;
            }
        }
        System.out.println("count is "+count);
        return count;
    }

    void main() {
        enterStudentsData();
        if (students.length < 5) return;
        do {
            choosen = displayMenu();
            switch (choosen) {
                case 1 -> showStudentsNames();
                case 2 -> showStudentGradeWithSubject();
                case 3 -> searchStudentByName();
                case 4 -> countPassedStudent();
                case 0 -> System.out.println("Existing");
                default -> System.out.println("invalid credentials");
            }
        } while (choosen != 0);
    }


}


