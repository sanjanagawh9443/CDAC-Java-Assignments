

package JavaAssignment;

import java.util.*;
import java.io.*;

// Renamed to PortalStudent to avoid duplicate class errors
class PortalStudent {
    int studid;
    String name;
    String degree;
    String email;

    public PortalStudent(int studid, String name, String degree, String email) {
        this.studid = studid;
        this.name = name;
        this.degree = degree;
        this.email = email;
    }

    // Formats the data for the CSV file
    public String toCSV() {
        return studid + "," + name + "," + degree + "," + email;
    }

    @Override
    public String toString() {
        return "ID: " + studid + " | Name: " + name + " | Degree: " + degree + " | Email: " + email;
    }
}

public class StudentCsvApp {
    static ArrayList<PortalStudent> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static String FILE_NAME = "students_data.csv";

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add New Student\n2. Display List\n3. Exit and Save to CSV");
            System.out.print("Choice: ");
            
            if (!sc.hasNextInt()) {
                sc.next(); 
                continue;
            }
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addNewStudent();
                    break;
                case 2:
                    displayAll();
                    break;
                case 3:
                    saveDataToCSV();
                    System.out.println("File saved as " + FILE_NAME + ". Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid selection!");
            }
        }
    }

    static void addNewStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Degree: ");
        String deg = sc.next();
        System.out.print("Enter Email: ");
        String mail = sc.next();

        list.add(new PortalStudent(id, name, deg, mail));
        System.out.println("Student added to current session.");
    }

    static void displayAll() {
        if (list.isEmpty()) {
            System.out.println("No students in the list.");
        } else {
            list.forEach(System.out::println);
        }
    }

    // Logic to write the ArrayList to a CSV file upon exit
    static void saveDataToCSV() {
        // try-with-resources handles closing the file automatically
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            // Adding CSV Header
            writer.println("studid,name,degree,email");
            
            for (PortalStudent s : list) {
                writer.println(s.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
