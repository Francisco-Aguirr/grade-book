import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Gradebook gradebook = new Gradebook("students.csv");
        FormerStudentManager formerManager = new FormerStudentManager("former_students.csv");
        Scanner scanner = new Scanner(System.in);
        int option;

        System.out.println("=== STUDENT GRADEBOOK SYSTEM ===");

        do {
            displayMenu();
            System.out.print("Choose an option: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    addStudentMenu(gradebook, scanner);
                    break;
                case 2:
                    gradebook.listAllStudents();
                    break;
                case 3:
                    addGradeMenu(gradebook, scanner);
                    break;
                case 4:
                    showAverageMenu(gradebook, scanner);
                    break;
                case 5:
                    editNameMenu(gradebook, scanner);
                    break;
                case 6:
                    editGradeMenu(gradebook, scanner);
                    break;
                case 7:
                    deleteStudentMenu(gradebook, formerManager, scanner);
                    break;
                case 8:
                    formerManager.listFormerStudents();
                    break;
                case 9:
                    System.out.println("Saving data... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (option != 9);

        scanner.close();
    }

    // Display menu options
    public static void displayMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1. Add new student");
        System.out.println("2. List all students");
        System.out.println("3. Add grade to student");
        System.out.println("4. Show student average");
        System.out.println("5. Edit student name");
        System.out.println("6. Edit student grade");
        System.out.println("7. Delete student (move to former students)");
        System.out.println("8. See former students");
        System.out.println("9. Exit");
    }

    // Function to add a student
    public static void addStudentMenu(Gradebook gradebook, Scanner scanner) {
        String name = "";
        boolean validName = false;

        while (!validName) {
            System.out.print("Enter student name (letters and spaces only): ");
            name = scanner.nextLine();

            if (isValidName(name)) {
                validName = true;
            } else {
                System.out.println("Error: Name can only contain letters and spaces. Try again.");
            }
        }

        int id = -1;
        boolean validId = false;

        while (!validId) {
            System.out.print("Enter student ID (positive number): ");
            id = scanner.nextInt();

            if (id > 0) {
                validId = true;
            } else {
                System.out.println("Error: ID must be positive. Try again.");
            }
        }
        scanner.nextLine();

        gradebook.addStudent(name, id);
    }

    // Function to add a grade
    public static void addGradeMenu(Gradebook gradebook, Scanner scanner) {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();

        double grade = -1;
        boolean validGrade = false;

        while (!validGrade) {
            System.out.print("Enter grade (0-100): ");
            grade = scanner.nextDouble();

            if (grade >= 0 && grade <= 100) {
                validGrade = true;
            } else {
                System.out.println("Error: Grade must be between 0 and 100. Try again.");
            }
        }
        scanner.nextLine(); // Clear buffer

        gradebook.addGradeToStudent(id, grade);
    }

    // Function to show average of a specific student
    public static void showAverageMenu(Gradebook gradebook, Scanner scanner) {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student student = gradebook.findStudentById(id);

        if (student != null) {
            double average = student.getAverage();
            System.out.println("Student: " + student.getName());
            System.out.println("Average grade: " + average);

            // Conditional to show pass/fail
            if (average >= 60) {
                System.out.println("Status: PASSING");
            } else {
                System.out.println("Status: FAILING");
            }
        } else {
            System.out.println("Student not found.");
        }
    }

    // Validate name contains only letters and spaces
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }

    // Edit student name menu
    public static void editNameMenu(Gradebook gradebook, Scanner scanner) {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter new name (letters and spaces only): ");
        String newName = scanner.nextLine();

        gradebook.editStudentName(id, newName);
    }

    // Edit grade menu
    public static void editGradeMenu(Gradebook gradebook, Scanner scanner) {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();

        // First show the student's grades
        Student student = gradebook.findStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            scanner.nextLine();
            return;
        }

        System.out.println("\nCurrent grades for " + student.getName() + ":");
        ArrayList<Double> grades = student.getGrades();
        if (grades.isEmpty()) {
            System.out.println("No grades recorded yet.");
            scanner.nextLine();
            return;
        }

        for (int i = 0; i < grades.size(); i++) {
            System.out.println(i + ". " + grades.get(i));
        }

        System.out.print("\nEnter grade index to edit (0 to " + (grades.size() - 1) + "): ");
        int gradeIndex = scanner.nextInt();

        double newGrade = -1;
        boolean validGrade = false;

        while (!validGrade) {
            System.out.print("Enter new grade (0-100): ");
            newGrade = scanner.nextDouble();

            if (newGrade >= 0 && newGrade <= 100) {
                validGrade = true;
            } else {
                System.out.println("Error: Grade must be between 0 and 100. Try again.");
            }
        }
        scanner.nextLine();

        gradebook.editStudentGrade(id, gradeIndex, newGrade);
    }

    // Delete student menu
    public static void deleteStudentMenu(Gradebook gradebook, FormerStudentManager formerManager, Scanner scanner) {
        System.out.print("Enter student ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Are you sure? (yes/no): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            gradebook.deleteStudent(id, formerManager);
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
}