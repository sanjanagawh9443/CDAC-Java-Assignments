
package JavaAssignment;
import java.util.Scanner;

class AssignmentStudent {
    int studid;
    String name;
    int m1, m2, m3;
    double gpa;

    public AssignmentStudent(int id, String n, int mark1, int mark2, int mark3) {
        this.studid = id;
        this.name = n;
        this.m1 = mark1;
        this.m2 = mark2;
        this.m3 = mark3;
        this.gpa = calculateGPA(); 
    }

    public double calculateGPA() {
        return (1.0/3.0)*m1 + (1.0/2.0)*m2 + (1.0/4.0)*m3;
    }

    public void displayDetails() {
        System.out.println("ID: " + studid + " | Name: " + name + 
                           " | M1: " + m1 + " | M2: " + m2 + " | M3: " + m3 + 
                           " | GPA: " + String.format("%.2f", gpa));
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many students? ");
        int count = sc.nextInt();
        

        AssignmentStudent[] students = new AssignmentStudent[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter details for Student " + (i + 1));
            System.out.print("ID: "); int id = sc.nextInt();
            sc.nextLine(); 
            System.out.print("Name: "); String name = sc.nextLine();
            System.out.print("Marks M1, M2, M3: ");
            int m1 = sc.nextInt(); int m2 = sc.nextInt(); int m3 = sc.nextInt();
         
            students[i] = new AssignmentStudent(id, name, m1, m2, m3);
        }

        int choice;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Display All\n2. Search ID\n3. Search Name\n4. Show GPA\n5. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (AssignmentStudent s : students) s.displayDetails();
                    break;
                case 2:
                    System.out.print("ID to search: ");
                    int sid = sc.nextInt();
                    for (AssignmentStudent s : students) if(s.studid == sid) s.displayDetails();
                    break;
                case 3:
                    sc.nextLine();
                    System.out.print("Name to search: ");
                    String sname = sc.nextLine();
                    for (AssignmentStudent s : students) if(s.name.equalsIgnoreCase(sname)) s.displayDetails();
                    break;
                case 4:
                    System.out.print("Enter ID for GPA: ");
                    int gid = sc.nextInt();
                    for (AssignmentStudent s : students) if(s.studid == gid) System.out.println("GPA: " + s.gpa);
                    break;
            }
        } while (choice != 5);
        sc.close();
    }
}
