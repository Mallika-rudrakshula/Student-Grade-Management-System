import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class StudentGradeManagementSystem {

    // Store Student Name -> Grade
    private static HashMap<String, Integer> studentGrades = new HashMap<>();

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n====== Student Grade Management System ======");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Generate Grade Report (Sorted)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    generateReport();
                    break;

                case 4:
                    System.out.println("Thank you! Program exited.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }

    // Add student name and grade
    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter student grade: ");
        int grade = sc.nextInt();
        sc.nextLine(); // clear buffer

        studentGrades.put(name, grade);
        System.out.println("Student added successfully.");
    }

    // View all students
    private static void viewStudents() {
        if (studentGrades.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n--- Student List ---");
        for (Map.Entry<String, Integer> entry : studentGrades.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // Generate sorted grade report
    private static void generateReport() {
        if (studentGrades.isEmpty()) {
            System.out.println("No data available to generate report.");
            return;
        }

        List<Map.Entry<String, Integer>> list =
                new ArrayList<>(studentGrades.entrySet());

        // Sort students by grade (Descending order)
        list.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("\n--- Student Grade Report (Sorted by Grade) ---");
        for (Map.Entry<String, Integer> entry : list) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
