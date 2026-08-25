import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    double marks;

    Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    String getGrade() {
        if (marks >= 90) {
            return "A+";
        } else if (marks >= 80) {
            return "A";
        } else if (marks >= 70) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else if (marks >= 50) {
            return "D";
        } else {
            return "F";
        }
    }
}

public class StudentGradeTracker {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addStudent() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll number: ");
        int rollNo = sc.nextInt();

        System.out.print("Enter marks (0-100): ");
        double marks = sc.nextDouble();
        sc.nextLine();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        Student student = new Student(name, rollNo, marks);

        students.add(student);

        System.out.println("Student added successfully!");
    }

    public static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n========== STUDENT REPORT ==========");

        for (Student student : students) {

            System.out.println("Name     : " + student.name);
            System.out.println("Roll No  : " + student.rollNo);
            System.out.println("Marks    : " + student.marks);
            System.out.println("Grade    : " + student.getGrade());
            System.out.println("------------------------------------");
        }
    }

    public static void calculateAverage() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        double total = 0;

        for (Student student : students) {
            total += student.marks;
        }

        double average = total / students.size();

        System.out.printf("Average Marks: %.2f%n", average);
    }

    public static void findHighest() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        Student highest = students.get(0);

        for (Student student : students) {

            if (student.marks > highest.marks) {
                highest = student;
            }
        }

        System.out.println("Highest Marks:");
        System.out.println("Name  : " + highest.name);
        System.out.println("Marks : " + highest.marks);
    }

    public static void findLowest() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        Student lowest = students.get(0);

        for (Student student : students) {

            if (student.marks < lowest.marks) {
                lowest = student;
            }
        }

        System.out.println("Lowest Marks:");
        System.out.println("Name  : " + lowest.name);
        System.out.println("Marks : " + lowest.marks);
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n========== STUDENT GRADE TRACKER ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Calculate Average");
            System.out.println("4. Find Highest Marks");
            System.out.println("5. Find Lowest Marks");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    calculateAverage();
                    break;

                case 4:
                    findHighest();
                    break;

                case 5:
                    findLowest();
                    break;

                case 6:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
