/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package RC;

/**
 *
 * @author Student
 */

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStudents = input.nextInt();
        input.nextLine(); 

        System.out.print("Enter number of subjects: ");
        int numSubjects = input.nextInt();

        System.out.print("Enter number of semesters: ");
        int numSemesters = input.nextInt();
        input.nextLine(); 

        // this array  is to store student objects
        Student[] students = new Student[numStudents];

        //  This Loop is to enter student data
        for (int i = 0; i < students.length; i++) {

            System.out.println("\nEnter details for Student " + (i + 1));

            System.out.print("Name: ");
            String name = input.nextLine();

            System.out.print("Age: ");
            int age = input.nextInt();

            // 
            students[i] = new Student(name, age, numSubjects, numSemesters);

            // This is to enter marks for each subject and semester
            for (int j = 0; j < numSubjects; j++) {
                for (int k = 0; k < numSemesters; k++) {
                    System.out.print("Enter mark for Subject " + (j + 1) + ", Semester " + (k + 1) + ": ");
                    int mark = input.nextInt();
                    students[i].setMarks(j, k, mark);  // Set the mark in the 2D array
                }
            }

            input.nextLine();
        }

        // This is to display all reports

        for (Student s : students) {
            s.displayReport();
        }

        input.close();
    }
}