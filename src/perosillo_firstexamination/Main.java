/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perosillo_firstexamination;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentLibrary library = new StudentLibrary();

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    enrollStudent(scanner, library);
                    break;
                case "2":
                    displayAll(library);
                    break;
                case "3":
                    removeStudent(scanner, library);
                    break;
                case "0":
                    System.out.println("Exiting. Goodbye.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Student Enrollment System ---");
        System.out.println("1. Enroll a student");
        System.out.println("2. Display all enrolled students");
        System.out.println("3. Remove a student by full name");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void enrollStudent(Scanner scanner, StudentLibrary library) {
        System.out.print("Full Name: ");
        String fullName = scanner.nextLine().trim();

        System.out.print("Address: ");
        String address = scanner.nextLine().trim();

        System.out.print("Gender: ");
        String gender = scanner.nextLine().trim();

        int gradeLevel = readInt(scanner, "Grade Level: ");
        double gwa = readDouble(scanner, "GWA (%): ");

        Student s = new Student(fullName, address, gender, gradeLevel, gwa);
        library.addStudent(s);
        System.out.println("Enrolled. Remarks: " + s.getRecord().getRemarks());
    }

    private static void displayAll(StudentLibrary library) {
        List<Student> all = library.getAllStudents();
        if (all.isEmpty()) {
            System.out.println("No students enrolled yet.");
            return;
        }
        System.out.println("\n=== Enrolled Students ===");
        for (Student s : all) s.displayInfo();
    }

    private static void removeStudent(Scanner scanner, StudentLibrary library) {
        System.out.print("Enter full name of student to remove: ");
        String name = scanner.nextLine().trim();
        boolean removed = library.removeStudentByName(name);
        if (removed) System.out.println("Student removed.");
        else System.out.println("Student not found.");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                double val = Double.parseDouble(line);
                if (val < 0 || val > 100) {
                    System.out.println("Enter a percentage between 0 and 100.");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }
}
    

