/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RC;

/**
 *
 * @author Student
 */
public class Student extends Person {
    private int[][] marks;

    public Student(String name, int age, int numSubjects, int numSemesters) {
        super(name, age);  // This is to inherit name and age from Person class
        this.marks = new int[numSubjects][numSemesters];
    }

    // This method is to enter marks for each semester
    public void setMarks(int subjectIndex, int semesterIndex, int mark) {
        if (subjectIndex >= 0 && subjectIndex < marks.length && semesterIndex >= 0 && semesterIndex < marks[0].length) {
            marks[subjectIndex][semesterIndex] = mark;
        }
    }

    // MThis method is to calculate the average of marks for each student across all subjects and semesters
    public double calculateAverage() {
        int sum = 0;
        int totalSubjects = marks.length;
        int totalSemesters = marks[0].length;

        // This loop goes through the array and calculate the total sum of marks
        for (int i = 0; i < totalSubjects; i++) {
            for (int j = 0; j < totalSemesters; j++) {
                sum += marks[i][j];
            }
        }

        return (double) sum / (totalSubjects * totalSemesters);  // Return average
    }

    // Display the report for a student
    public void displayReport() {
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());

        // This is to display marks for each subject across all semesters
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Subject " + (i + 1) + " marks: ");
            for (int j = 0; j < marks[i].length; j++) {
                System.out.print(marks[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Average: " + calculateAverage());
    }
}