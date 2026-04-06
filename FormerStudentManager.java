import java.io.*;
// import java.util.ArrayList;

public class FormerStudentManager {
    private String filename;
    
    public FormerStudentManager(String filename) {
        this.filename = filename;
    }
    
    // Save a deleted student to former students file
    public void addFormerStudent(Student student) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename, true))) {
            // Format: id,name,grades (comma separated)
            String line = student.getId() + "," + student.getName();
            for (double grade : student.getGrades()) {
                line += "," + grade;
            }
            writer.println(line);
            System.out.println("Student moved to former students archive.");
        } catch (IOException e) {
            System.out.println("Error saving to former students: " + e.getMessage());
        }
    }
    
    // Display all former students
    public void listFormerStudents() {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("No former students records found.");
            return;
        }
        
        System.out.println("\n=== FORMER STUDENTS ===");
        int count = 0;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    
                    System.out.println("ID: " + id + " | Name: " + name);
                    
                    // Show grades if any
                    if (parts.length > 2) {
                        System.out.print("   Former grades: ");
                        for (int i = 2; i < parts.length; i++) {
                            System.out.print(parts[i] + " ");
                        }
                        System.out.println();
                    }
                    System.out.println("---");
                    count++;
                }
            }
            System.out.println("Total former students: " + count);
        } catch (IOException e) {
            System.out.println("Error loading former students: " + e.getMessage());
        }
    }
}
