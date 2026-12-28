package day8;
import java.util.*;
public class main {
	static Scanner sc = new Scanner(System.in);
    static student[] students = new student[100];
    static int count = 0;
    static int searchStudent(int id) {
        for (int i=0;i<count;i++) {
            if (students[i].getStudentId()==id) {
                return i;
            }
        }
        return -1;
    }
    static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    static double readMarks(String message) {
        while (true) {
            try {
                System.out.print(message);
                double marks=Double.parseDouble(sc.nextLine().trim());

                if (marks>=0 && marks<=100) {
                    return marks;
                }

                System.out.println("Marks must be between 0 and 100.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter valid marks.");
            }
        }
    }
    static void addStudent() {

        if (count==100) {
            System.out.println("Student array is full.");
            return;
        }

        int id=readInt("Enter Student ID: ");

        if (id<=0) {
            System.out.println("Student ID must be positive.");
            return;
        }
        if (searchStudent(id)!=-1) {
            System.out.println("Duplicate Student ID. Cannot add.");
            return;
        }
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Student name cannot be empty.");
            return;
        }

        System.out.print("Enter Department: ");
        String department = sc.nextLine().trim();

        if (department.isEmpty()) {
            System.out.println("Department cannot be empty.");
            return;
        }

        double marks=readMarks("Enter Marks: ");
        students[count]=new student(id, name, department, marks);
        count++;
        System.out.println("Student added successfully.");
    }
    static void displayAllStudents() {
        if (count==0){
            System.out.println("No student records available.");
            return;
        }
        System.out.println("\n    STUDENT DETAILS     ");
        System.out.printf("%-10s %-20s %-15s %-10s%n",
                "ID", "Name", "Department", "Marks");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-10d %-20s %-15s %-10.2f%n",
                    students[i].getStudentId(),
                    students[i].getStudentName(),
                    students[i].getDepartment(),
                    students[i].getMarks());
        }
    }
    static void search() {
        int id=readInt("Enter Student ID: ");
        int index = searchStudent(id);
        if (index==-1) {
            System.out.println("Student not found.");
        } else {
            System.out.println("\nStudent found:");
            students[index].displayStudent();
        }
    }
    static void updateMarks() {
        int id=readInt("Enter Student ID: ");
        int index=searchStudent(id);
        if (index==-1) {
            System.out.println("Student not found.");
            return;
        }
        double newMarks=readMarks("Enter New Marks: ");
        students[index].setMarks(newMarks);
        System.out.println("Marks updated successfully.");
        System.out.println("Updated Marks: "
                + students[index].getMarks());
    }
    static void findTopper() {
        if (count==0) {
            System.out.println("No student records available.");
            return;
        }
        int topper=0;
        for (int i=1;i<count;i++) {
            if (students[i].getMarks() >
                    students[topper].getMarks()) {
                topper=i;
            }
        }
        System.out.println("\n===== TOPPER DETAILS =====");
        students[topper].displayStudent();
    }
    static void displayPassedStudents() {
        if (count==0) {
            System.out.println("No student records available.");
            return;
        }
        boolean found=false;
        System.out.println("\n===== PASSED STUDENTS =====");

        for (int i=0;i<count;i++) {
            if (students[i].isPassed()) {
                System.out.println("Student ID: "+students[i].getStudentId());
                System.out.println("Name: "+students[i].getStudentName());
                System.out.println("Marks: "+students[i].getMarks());
                System.out.println("----------------------");
                found=true;
            }
        }
        if (!found) {
            System.out.println("No students have passed.");
        }
    }
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Find Topper");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Exit");
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayAllStudents();
                    break;
                case 3:
                    search();
                    break;
                case 4:
                    updateMarks();
                    break;
                case 5:
                    findTopper();
                    break;
                case 6:
                    displayPassedStudents();
                    break;
                case 7:
                    System.out.println(
                            "Exiting Student Record Management System.");
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice!=7);
        sc.close();
    }
}
