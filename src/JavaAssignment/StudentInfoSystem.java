

package JavaAssignment;
import java.util.Scanner;

class Student {
    int studid;
    String name;
    int m1, m2, m3;

    // Constructor to store student data
    public Student(int id, String n, int mark1, int mark2, int mark3) {
        this.studid = id;
        this.name = n;
        this.m1 = mark1;
        this.m2 = mark2;
        this.m3 = mark3;
    }

    // Method to display details in the required format
    public void displayDetails() {
        System.out.println("____________");
        System.out.println("Student Id: " + studid);
        System.out.println("Name: " + name);
        System.out.println("M1: " + m1);
        System.out.println("M2: " + m2);
        System.out.println("M3: " + m3);
    }
}

public class StudentInfoSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[2]; // Array to store 2 students

        // 1. Accept Information
        for (int i = 0; i < 2; i++) {
            System.out.println("Enter details for Student " + (i + 1));
            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // Clear buffer
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("M1 Marks: ");
            int m1 = sc.nextInt();
            System.out.print("M2 Marks: ");
            int m2 = sc.nextInt();
            System.out.print("M3 Marks: ");
            int m3 = sc.nextInt();

            students[i] = new Student(id, name, m1, m2, m3);
            System.out.println();
        }

        // 2. Display Information
        System.out.println("Student Details:");
        for (Student s : students) {
            s.displayDetails();
        }
        
        sc.close();
    }
}
