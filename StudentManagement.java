import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] students = new String[10]; // store up to 10 students
        int n = 0; // counter for students

        System.out.println("Welcome to the Student Management System!");

        while(true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add student");
            System.out.println("2. View students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if(choice == 1) {
                if(n < students.length) {
                    System.out.print("Enter student name: ");
                    students[n++] = sc.nextLine();
                    System.out.println("Student added successfully!");
                } else {
                    System.out.println("Student list is full!");
                }
            } else if(choice == 2) {
                if(n == 0) {
                    System.out.println("No students to display.");
                } else {
                    System.out.println("Students List:");
                    for(int i = 0; i < n; i++) {
                        System.out.println((i+1) + ". " + students[i]);
                    }
                }
            } else if(choice == 3) {
                System.out.println("Exiting Student Management System. Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }

        sc.close();
    }
}