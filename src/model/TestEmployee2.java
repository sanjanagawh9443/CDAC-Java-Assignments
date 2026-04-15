
package model;

import java.util.List;

public class TestEmployee2 {
    public static void main(String[] args) {
        EmployeeDao dao = new EmployeeDaoImpl();
        
        System.out.println("--- All Employees ---");
        List<Employee> list = dao.findAll();
        for (Employee e : list) {
            System.out.println(e);
        }
    }
}
