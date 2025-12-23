import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    private final String name;
    private final int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int count = scanner.nextInt();
        scanner.nextLine(); // clear buffer

        for (int i = 1; i <= count; i++) {
            System.out.println("\nStudent " + i);

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Marks: ");
            int marks = scanner.nextInt();
            scanner.nextLine();

            students.add(new Student(name, marks));
            System.out.println("Student record added successfully.");
        }

        displaySummary(students);
        scanner.close();
    }

    private static void displaySummary(List<Student> students) {

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (Student student : students) {
            int marks = student.getMarks();
            total += marks;
            highest = Math.max(highest, marks);
            lowest = Math.min(lowest, marks);
        }

        double average = (double) total / students.size();

        System.out.println("\n========== STUDENT SUMMARY REPORT ==========");
        for (Student student : students) {
        System.out.printf(
            "Name: %-15s Marks: %d%n",
            student.getName(),
            student.getMarks()
            );
        }

        System.out.println("-------------------------------------------");
        System.out.printf("Average Marks : %.2f%n", average);
        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest Marks  : " + lowest);
        System.out.println("\nAll student records have been successfully recorded.");
    }
}
