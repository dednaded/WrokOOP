
package university;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== UNIVERSITY MANAGEMENT SYSTEM =====");

        // =====================================
        // 1. STUDENT CLASS
        // =====================================

        System.out.println("\n===== STUDENT SECTION =====");

        // No-argument constructor
        Student defaultStudent = new Student();

        System.out.println("Default student: "
                + defaultStudent.getFullName());

        // Parameterized constructor with Scanner input
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();

        System.out.print("Enter student full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter student age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter student GPA (0.0 - 4.0): ");
        double gpa = Double.parseDouble(scanner.nextLine());

        Student student1 = new Student(
                studentId, fullName, age, gpa, true
        );

        // Demonstrating getters
        System.out.println("\nStudent information:");
        System.out.println("ID: " + student1.getStudentId());
        System.out.println("Name: " + student1.getFullName());
        System.out.println("Age: " + student1.getAge());
        System.out.println("GPA: " + student1.getGpa());
        System.out.println("Enrolled: " + student1.isEnrolled());

        // Demonstrating a setter: before and after
        System.out.println("\nChanging student age:");
        System.out.println("Before: " + student1.getAge());

        student1.setAge(20);

        System.out.println("After: " + student1.getAge());

        // Demonstrating a method that changes object state
        System.out.println("\nUpdating GPA:");
        System.out.println("Before: " + student1.getGpa());

        student1.updateGpa(3.8);

        System.out.println("After: " + student1.getGpa());

        // Demonstrating a method that returns a value
        System.out.println("Academic status: "
                + student1.getAcademicStatus());

        // Creating additional Student objects
        Student student2 = new Student(
                "S102", "Alex Johnson", 19, 3.2, true
        );

        Student student3 = new Student(
                "S103", "Sarah Wilson", 20, 3.9, true
        );

        // Array of 3 Student objects
        Student[] students = {
                student1, student2, student3
        };

        // Processing array using a loop
        System.out.println("\n===== STUDENT LIST =====");

        for (int i = 0; i < students.length; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.println("Name: "
                    + students[i].getFullName());

            System.out.println("ID: "
                    + students[i].getStudentId());

            System.out.println("GPA: "
                    + students[i].getGpa());

            System.out.println("Status: "
                    + students[i].getAcademicStatus());
        }


        // =====================================
        // 2. COURSE CLASS
        // =====================================

        System.out.println("\n===== COURSE SECTION =====");

        // No-argument constructor
        Course defaultCourse = new Course();

        System.out.println("Default course: "
                + defaultCourse.getCourseName());

        // Parameterized constructor
        Course course1 = new Course(
                "CS101",
                "Introduction to Programming",
                5,
                15000.0,
                true
        );

        Course course2 = new Course(
                "MATH101",
                "Mathematics",
                4,
                12000.0,
                true
        );

        System.out.println("\nCourse information:");
        System.out.println("Code: " + course1.getCourseCode());
        System.out.println("Name: " + course1.getCourseName());
        System.out.println("Credits: " + course1.getCredits());
        System.out.println("Tuition fee per credit: "
                + course1.getTuitionFee());
        System.out.println("Available: " + course1.isAvailable());

        // Demonstrating a method that returns a value
        System.out.println("Total course cost: "
                + course1.calculateCourseCost());

        // Demonstrating a method that changes object state
        System.out.println("\nChanging course availability:");

        System.out.println("Before: " + course1.isAvailable());

        course1.changeAvailability(false);

        System.out.println("After: " + course1.isAvailable());

        // Demonstrating a setter
        System.out.println("\nChanging course credits:");

        System.out.println("Before: " + course1.getCredits());

        course1.setCredits(6);

        System.out.println("After: " + course1.getCredits());


        // =====================================
        // 3. ENROLLMENT CLASS
        // =====================================

        System.out.println("\n===== ENROLLMENT SECTION =====");

        // No-argument constructor
        Enrollment defaultEnrollment = new Enrollment();

        System.out.println("Default enrollment ID: "
                + defaultEnrollment.getEnrollmentId());

        // Parameterized constructor
        Enrollment enrollment1 = new Enrollment(
                "E101",
                student1,
                course2,
                92.0,
                true
        );

        // Demonstrating getters
        System.out.println("\nEnrollment information:");

        System.out.println("Enrollment ID: "
                + enrollment1.getEnrollmentId());

        System.out.println("Student: "
                + enrollment1.getStudent().getFullName());

        System.out.println("Course: "
                + enrollment1.getCourse().getCourseName());

        System.out.println("Grade: "
                + enrollment1.getGrade());

        System.out.println("Active: "
                + enrollment1.isActive());

        // Demonstrating a method that returns a value
        System.out.println("Final result: "
                + enrollment1.calculateFinalResult());

        // Demonstrating another method that returns a value
        System.out.println("Passed: "
                + enrollment1.isPassed());

        // Demonstrating a setter
        System.out.println("\nChanging enrollment grade:");

        System.out.println("Before: " + enrollment1.getGrade());

        enrollment1.setGrade(85.0);

        System.out.println("After: " + enrollment1.getGrade());

        // Demonstrating a method that changes object state
        System.out.println("\nCancelling enrollment:");

        System.out.println("Before: " + enrollment1.isActive());

        enrollment1.cancelEnrollment();

        System.out.println("After: " + enrollment1.isActive());


        // =====================================
        // 4. STATIC METHOD
        // =====================================

        System.out.println("\n===== STATIC METHOD =====");

        // Calling static method using class name
        System.out.println("Total students created: "
                + Student.getTotalStudents());


        // =====================================
        // 5. FINAL SUMMARY
        // =====================================

        System.out.println("\n===== FINAL SUMMARY =====");

        System.out.println("Student: "
                + student1.getFullName());

        System.out.println("Course: "
                + course1.getCourseName());

        System.out.println("Enrollment result: "
                + enrollment1.calculateFinalResult());

        System.out.println("\nProgram finished successfully!");

        scanner.close();
    }
}
