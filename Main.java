package com.api.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Rahul", "BCA", 85));
        students.add(new Student(102, "Anjali", "BCA", 95));
        students.add(new Student(103, "Kiran", "BSc", 72));
        students.add(new Student(104, "Asha", "BCA", 67));
        students.add(new Student(105, "Sagar", "BCom", 55));
        students.add(new Student(106, "Sneha", "BCA", 91));

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Student Result System =====");
            System.out.println("1. Display Students");
            System.out.println("2. Students Above 80 Marks");
            System.out.println("3. Sort by Marks");
            System.out.println("4. Count Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nStudent List");
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 2:
                    System.out.println("\nStudents Above 80 Marks");
                    for (Student s : students) {
                        if (s.getMarks() > 80) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:
                    Collections.sort(students, new Comparator<Student>() {
                        @Override
                        public int compare(Student s1, Student s2) {
                            return (int) (s2.getMarks() - s1.getMarks());
                        }
                    });

                    System.out.println("\nStudents Sorted by Marks");
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 4:
                    System.out.println("Total Students = " + students.size());
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}

