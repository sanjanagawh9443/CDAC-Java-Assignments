

package JavaAssignment;

import java.util.*;
import java.io.*;

// Renamed to ScholarRecord to avoid "Duplicate Class" error
class ScholarRecord {
    int studid;
    String name;
    String degree;
    String email;

    public ScholarRecord(int studid, String name, String degree, String email) {
        this.studid = studid;
        this.name = name;
        this.degree = degree;
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-10s | Degree: %-5s | Email: %s", 
                              studid, name, degree, email);
    }
}

public class StudentReader {
    static ArrayList<ScholarRecord> list = new ArrayList<>();
    static String FILE_NAME = "students_data.csv";

    public static void main(String[] args) {
        System.out.println("--- Reading Data from CSV File ---");
        
        loadData();

        if (list.isEmpty()) {
            System.out.println("No data found. Ensure 'students_data.csv' exists in the folder.");
        } else {
            System.out.println("Found " + list.size() + " student records:\n");
            // Displaying all Student information on the screen
            for (ScholarRecord s : list) {
                System.out.println(s);
            }
        }
    }

    static void loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            
            // Skip the header row (studid,name,degree,email)
            br.readLine(); 
            
            while ((line = br.readLine()) != null) {
                // Split by comma
                String[] data = line.split(",");
                
                if (data.length == 4) {
                    // Convert back to appropriate types
                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    String degree = data[2].trim();
                    String email = data[3].trim();
                    
                    // Store in ArrayList
                    list.add(new ScholarRecord(id, name, degree, email));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error processing file: " + e.getMessage());
        }
    }
}
