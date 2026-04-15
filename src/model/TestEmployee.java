
package model;

public class TestEmployee {
    public static void main(String[] args) {
      
        SalariedEmp se = new SalariedEmp(1, "John", "9876543210", "HR", "Manager", 50000.0);
        
        System.out.println(se);
        System.out.println("Salary: " + se.calculateSal());
        
      
        ContractEmp ce = new ContractEmp(2, "Alice", "1234567890", "IT", "Developer", 40.0f, 500.0);
        System.out.println(ce);
        System.out.println("Contract Salary: " + ce.calculateSal());
    }
}
