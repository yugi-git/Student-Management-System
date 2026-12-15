import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private String department;
    private double mark;

    public Student(int id, String name, String department, double mark) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.mark = mark;
    }

    public int getId() {
        return id;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Mark: " + mark);
        System.out.println("-------------------------");
    }
}

public class StudentManagementSystem {
    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\nSTUDENT MANAGEMENT SYSTEM");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    System.out.println("Thank you for using the application.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);

        scanner.close();
    }

    private static void addStudent() {
        System.out.print("Enter student ID: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid ID: ");
            scanner.next();
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        if (findStudent(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter department: ");
        String department = scanner.nextLine().trim();

        System.out.print("Enter mark: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Enter a valid mark: ");
            scanner.next();
        }
        double mark = scanner.nextDouble();
        scanner.nextLine();

        if (mark < 0 || mark > 100) {
            System.out.println("Mark must be between 0 and 100.");
            return;
        }

        students.add(new Student(id, name, department, mark));
        System.out.println("Student added successfully.");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            student.display();
        }
    }

    private static void searchStudent() {
        System.out.print("Enter student ID to search: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid ID: ");
            scanner.next();
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        Student student = findStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
        } else {
            student.display();
        }
    }

    private static Student findStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }
}
