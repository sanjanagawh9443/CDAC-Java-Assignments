

package JavaAssignment;

import java.util.*;
import java.io.*;

// Step 1: Implement Serializable to allow object writing
class SerializableStudent implements Serializable {
    private static final long serialVersionUID = 1L; // Recommended for Serializable classes
    int studid;
    String name;
    String degree;
    String email;

    public SerializableStudent(int studid, String name, String degree, String email) {
        this.studid = studid;
        this.name = name;
        this.degree = degree;
        this.email = email;
    }

    @Override
    public String toString() {
        return "ID: " + studid + " | Name: " + name + " | Degree: " + degree + " | Email: " + email;
    }
}

public class ObjectSaveApp {
    static ArrayList<SerializableStudent> studentList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static String FILE_NAME = "students_objects.dat"; // Changed extension to .dat for binary data

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Object Serialization Menu ---");
            System.out.println("1. Add Student\n2. Display Current List\n3. Exit (Save Objects to File)");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayList();
                    break;
                case 3:
                    saveObjectsToFile();
                    System.out.println("Objects saved successfully. Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter ID, Name, Degree, Email: ");
        int id = sc.nextInt();
        String name = sc.next();
        String deg = sc.next();
        String mail = sc.next();
        studentList.add(new SerializableStudent(id, name, deg, mail));
        System.out.println("Student added.");
    }

    static void displayList() {
        if (studentList.isEmpty()) System.out.println("No students in list.");
        else studentList.forEach(System.out::println);
    }

    // Step 2: Use ObjectOutputStream to write the entire ArrayList at once
    static void saveObjectsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(studentList);
        } catch (IOException e) {
            System.out.println("Error saving objects: " + e.getMessage());
        }
    }
}
