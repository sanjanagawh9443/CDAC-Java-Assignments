
package JavaAssignment;
import java.util.*;


class EmpRecord implements Comparable<EmpRecord> {
    int id;
    String name, dept, designation;
    double sal;

    public EmpRecord(int id, String name, double sal, String dept, String designation) {
        this.id = id;
        this.name = name;
        this.sal = sal;
        this.dept = dept;
        this.designation = designation;
    }


    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        EmpRecord other = (EmpRecord) obj;
        return id == other.id;
    }

   
    @Override
    public int compareTo(EmpRecord other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Dept: " + dept + " | Sal: " + sal;
    }
}

public class EmployeeCollectionDemo {
    public static void main(String[] args) {
        
        // --- Part A: HashSet (No Duplicates Allowed) ---
        HashSet<EmpRecord> empSet = new HashSet<>();
        
        empSet.add(new EmpRecord(101, "Amit", 50000, "IT", "Dev"));
        empSet.add(new EmpRecord(102, "Sita", 60000, "HR", "Manager"));
    
        empSet.add(new EmpRecord(101, "Amit Duplicate", 55000, "Sales", "Lead"));

        System.out.println("--- HashSet Output (Duplicates Blocked by ID) ---");
        for (EmpRecord e : empSet) {
            System.out.println(e);
        }

        // --- Part B: TreeMap (Sorted by ID) ---
        TreeMap<Integer, EmpRecord> empMap = new TreeMap<>();
        
        empMap.put(105, new EmpRecord(105, "Zoya", 45000, "Admin", "Clerk"));
        empMap.put(103, new EmpRecord(103, "Rahul", 70000, "IT", "Architect"));
        empMap.put(104, new EmpRecord(104, "Priya", 52000, "Finance", "Analyst"));

        System.out.println("\n--- TreeMap Output (Automatically Sorted by ID) ---");
        for (Map.Entry<Integer, EmpRecord> entry : empMap.entrySet()) {
            System.out.println("Key " + entry.getKey() + " => " + entry.getValue());
        }
    }
}

     
     


























