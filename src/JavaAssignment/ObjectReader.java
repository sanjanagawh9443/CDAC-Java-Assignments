
package JavaAssignment;

import java.util.*;
import java.io.*;

// Renamed to AcademicRecord to avoid duplicate class conflicts
// Must implement Serializable to be read by ObjectInputStream
class AcademicRecord implements Serializable {
    private static final long serialVersionUID = 2L; 
    int studid;
    String name;
    String degree;
    String email;

    @Override
    public String toString() {
        return "ID: " + studid + " | Name: " + name + " | Degree: " + degree + " | Email: " + email;
    }
}

public class ObjectReader {
    // The file name must match the one used in your Q13 saving program
    static String FILE_NAME = "students_objects.dat";

    public static void main(String[] args) {
        System.out.println("--- Reading Binary Data via ObjectInputStream ---");
        
        ArrayList<AcademicRecord> students = loadData();

        if (students == null || students.isEmpty()) {
            System.out.println("No records found. Please ensure the .dat file exists.");
        } else {
            System.out.println("Total Records Found: " + students.size() + "\n");
            for (AcademicRecord s : students) {
                System.out.println(s);
            }
        }
    }

    @SuppressWarnings("unchecked")
    static ArrayList<AcademicRecord> loadData() {
        ArrayList<AcademicRecord> list = null;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            // Reading the entire ArrayList object at once
            list = (ArrayList<AcademicRecord>) ois.readObject();
        } 
        catch (FileNotFoundException e) {
            System.out.println("File not found: " + FILE_NAME);
        } 
        catch (IOException | ClassNotFoundException e) {
            System.out.println("Error during reading: " + e.getMessage());
        }

        return list;
    }
}
