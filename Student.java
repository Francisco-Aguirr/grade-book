import java.util.ArrayList;

public class Student {
    // Variables (attributes)
    private String name;
    private int id;
    private ArrayList<Double> grades;

    // Constructor
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
        this.grades = new ArrayList<Double>();
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public ArrayList<Double> getGrades() {
        return grades;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Add a single grade
    public void addGrade(double grade) {
        grades.add(grade);
    }

    // Calculate average
    public double getAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }

        double sum = 0.0;
        for (double grade : grades) {
            sum = sum + grade;
        }
        return sum / grades.size();
    }

    // Display student info
    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name);
        System.out.println("Grades: " + grades);
        System.out.println("Average: " + getAverage());
    }

    // Get a specific grade by position (index)
    public double getGradeAtIndex(int index) {
        if (index >= 0 && index < grades.size()) {
            return grades.get(index);
        }
        return -1;
    }

    // Edit a specific grade by position
    public void editGradeAtIndex(int index, double newGrade) {
        if (index >= 0 && index < grades.size()) {
            grades.set(index, newGrade);
        }
    }

    // Get number of grades
    public int getGradeCount() {
        return grades.size();
    }
}