import java.util.ArrayList;
import java.io.*;

public class Gradebook {
    // Collection from Java Framework
    private ArrayList<Student> students;
    private String filename;

    // Constructor with file name
    public Gradebook(String filename) {
        this.students = new ArrayList<Student>();
        this.filename = filename;
        loadFromFile(); // Auto-load when program starts
    }

    // Add a new student
    public void addStudent(String name, int id) {
        if (!isValidId(id)) {
            System.out.println("Error: ID must be a positive number (greater than 0).");
            return;
        }

        // Check if ID already exists
        if (findStudentById(id) != null) {
            System.out.println("Error: A student with ID " + id + " already exists.");
            return;
        }

        Student newStudent = new Student(name, id);
        students.add(newStudent);
        System.out.println("Student added: " + name + " (ID: " + id + ")");
        saveToFile();
    }

    // List all students
    public void listAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in gradebook.");
            return;
        }

        System.out.println("\n=== All Students ===");
        for (Student student : students) {
            student.displayInfo();
            System.out.println("---");
        }
    }

    // Find student by ID
    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null; // Not found
    }

    // Edit student name
    public void editStudentName(int id, String newName) {
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Error: Student with ID " + id + " not found.");
            return;
        }

        // Validate name format
        if (newName == null || newName.trim().isEmpty()) {
            System.out.println("Error: Name cannot be empty.");
            return;
        }

        String oldName = student.getName();
        student.setName(newName);
        saveToFile();
        System.out.println("Name changed from \"" + oldName + "\" to \"" + newName + "\"");
    }

    // Add grade to a specific student
    public void addGradeToStudent(int id, double grade) {
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Error: Student with ID " + id + " not found.");
            return;
        }

        // Validate grade (0-100)
        if (grade < 0 || grade > 100) {
            System.out.println("Error: Grade must be between 0 and 100.");
            return;
        }

        student.addGrade(grade);
        System.out.println("Grade " + grade + " added to " + student.getName());
        saveToFile(); // Auto-save after each change
    }

    // Get total number of students
    public int getStudentCount() {
        return students.size();
    }

    // SAVE to CSV file
    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Student student : students) {
                // Format: id,name,grade1,grade2,grade3,...
                String line = student.getId() + "," + student.getName();
                for (double grade : student.getGrades()) {
                    line += "," + grade;
                }
                writer.println(line);
            }
            System.out.println("Data saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // LOAD from CSV file
    private void loadFromFile() {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("No existing save file. Starting fresh.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 2)
                    continue;

                int id = Integer.parseInt(parts[0]);
                String name = parts[1];

                Student student = new Student(name, id);

                // Add grades (from index 2 onward)
                for (int i = 2; i < parts.length; i++) {
                    double grade = Double.parseDouble(parts[i]);
                    student.addGrade(grade);
                }

                students.add(student);
            }
            System.out.println("Loaded " + students.size() + " students from " + filename);
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing data: " + e.getMessage());
        }
    }

    // Validate ID is positive
    private boolean isValidId(int id) {
        return id > 0;
    }

    // Edit a specific grade of a student
    public void editStudentGrade(int id, int gradeIndex, double newGrade) {
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Error: Student with ID " + id + " not found.");
            return;
        }

        // Validate new grade
        if (newGrade < 0 || newGrade > 100) {
            System.out.println("Error: Grade must be between 0 and 100.");
            return;
        }

        // Check if grade index exists
        if (gradeIndex < 0 || gradeIndex >= student.getGradeCount()) {
            System.out.println("Error: Grade index " + gradeIndex + " doesn't exist.");
            System.out.println("Student has " + student.getGradeCount() + " grade(s).");
            return;
        }

        double oldGrade = student.getGradeAtIndex(gradeIndex);
        student.editGradeAtIndex(gradeIndex, newGrade);
        saveToFile();
        System.out.println("Grade changed from " + oldGrade + " to " + newGrade);
    }

    // Delete a student and move to former students archive
    public void deleteStudent(int id, FormerStudentManager formerManager) {
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Error: Student with ID " + id + " not found.");
            return;
        }

        // Save to former students archive first
        formerManager.addFormerStudent(student);

        // Remove from active list
        students.remove(student);
        saveToFile();

        System.out.println("Student \"" + student.getName() + "\" (ID: " + id + ") deleted from gradebook.");
    }
}