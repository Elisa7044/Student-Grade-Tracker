import java.util.ArrayList;
import java.util.Scanner;

/**
 * TASK 1: Student Grade Tracker
 * - Input and manage student grades
 * - Calculate average, highest, and lowest scores
 * - Uses ArrayList to store and manage data
 * - Displays a summary report of all students
 * - Console-based interface
 *
 * To run in NetBeans:
 * 1. Create a new Java Application project (e.g., "StudentGradeTracker")
 * 2. Replace the auto-generated Main class content with this file
 *    (or add this file to the project and delete the default Main)
 * 3. Make sure the public class name matches the file name: StudentGradeTracker.java
 * 4. Run the project (Shift+F6)
 */
public class StudentGradeTracker {

    // Represents a single student and their grades
    static class Student {
        private String name;
        private String rollNumber;
        private ArrayList<Double> grades;

        public Student(String name, String rollNumber) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.grades = new ArrayList<>();
        }

        public void addGrade(double grade) {
            grades.add(grade);
        }

        public double getAverage() {
            if (grades.isEmpty()) return 0.0;
            double sum = 0;
            for (double g : grades) sum += g;
            return sum / grades.size();
        }

        public double getHighest() {
            if (grades.isEmpty()) return 0.0;
            double max = grades.get(0);
            for (double g : grades) if (g > max) max = g;
            return max;
        }

        public double getLowest() {
            if (grades.isEmpty()) return 0.0;
            double min = grades.get(0);
            for (double g : grades) if (g < min) min = g;
            return min;
        }

        public String getName() { return name; }
        public String getRollNumber() { return rollNumber; }
        public ArrayList<Double> getGrades() { return grades; }

        public String getLetterGrade() {
            double avg = getAverage();
            if (avg >= 90) return "A";
            else if (avg >= 80) return "B";
            else if (avg >= 70) return "C";
            else if (avg >= 60) return "D";
            else return "F";
        }
    }

    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=========================================");
        System.out.println("      STUDENT GRADE TRACKER SYSTEM");
        System.out.println("=========================================");

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addGradeToStudent();
                    break;
                case 3:
                    viewStudentReport();
                    break;
                case 4:
                    viewSummaryReport();
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting... Thank you for using Student Grade Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n----------- MAIN MENU -----------");
        System.out.println("1. Add New Student");
        System.out.println("2. Add Grade to Student");
        System.out.println("3. View Individual Student Report");
        System.out.println("4. View Summary Report (All Students)");
        System.out.println("5. Exit");
        System.out.println("----------------------------------");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter roll number: ");
        String roll = scanner.nextLine();

        Student s = new Student(name, roll);
        students.add(s);
        System.out.println("Student \"" + name + "\" added successfully!\n");
    }

    private static void addGradeToStudent() {
        if (students.isEmpty()) {
            System.out.println("No students available. Please add a student first.\n");
            return;
        }
        Student s = findStudentByRoll();
        if (s == null) return;

        double grade = readDouble("Enter grade (0-100) for " + s.getName() + ": ");
        s.addGrade(grade);
        System.out.println("Grade added successfully!\n");
    }

    private static void viewStudentReport() {
        if (students.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }
        Student s = findStudentByRoll();
        if (s == null) return;

        System.out.println("\n----- Report for " + s.getName() + " (" + s.getRollNumber() + ") -----");
        System.out.println("Grades: " + s.getGrades());
        System.out.printf("Average: %.2f%n", s.getAverage());
        System.out.printf("Highest: %.2f%n", s.getHighest());
        System.out.printf("Lowest : %.2f%n", s.getLowest());
        System.out.println("Letter Grade: " + s.getLetterGrade());
        System.out.println("-------------------------------------------\n");
    }

    private static void viewSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }

        System.out.println("\n========================================================================");
        System.out.printf("%-15s %-10s %-10s %-10s %-10s %-8s%n",
                "Name", "Roll No", "Average", "Highest", "Lowest", "Grade");
        System.out.println("========================================================================");

        double classTotal = 0;
        for (Student s : students) {
            System.out.printf("%-15s %-10s %-10.2f %-10.2f %-10.2f %-8s%n",
                    s.getName(), s.getRollNumber(), s.getAverage(),
                    s.getHighest(), s.getLowest(), s.getLetterGrade());
            classTotal += s.getAverage();
        }
        System.out.println("========================================================================");
        System.out.printf("Class Average: %.2f%n", classTotal / students.size());
        System.out.println("Total Students: " + students.size());
        System.out.println("========================================================================\n");
    }

    private static Student findStudentByRoll() {
        System.out.print("Enter roll number: ");
        String roll = scanner.nextLine();
        for (Student s : students) {
            if (s.getRollNumber().equalsIgnoreCase(roll)) {
                return s;
            }
        }
        System.out.println("Student not found!\n");
        return null;
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. " + prompt);
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. " + prompt);
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        return value;
    }
}
