

package model; 

public class TestEmployee3 {
    public static void main(String[] args) {
        EmployeeDao dao = new EmployeeDaoImpl();
        
        System.out.println("--- All Employees ---");
        dao.findAll().forEach(System.out::println);
        
        System.out.println("\n--- Searching for ID 12 ---");
        System.out.println(dao.findById(12));
    }
}
