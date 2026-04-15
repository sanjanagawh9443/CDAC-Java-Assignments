package model;

import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao {
    
    static List<Employee> elist = new ArrayList<>();

    static {
        elist.add(new SalariedEmp(12, "Rajesh", "4444", "Hr", "mgr", 45678));
        elist.add(new ContractEmp(13, "Rajani", "55555", "admin", "asst", 45, 6666));
    }

    @Override
    public boolean save(Employee e) {
        return elist.add(e);
    }

    @Override
    public List<Employee> findAll() {
        return elist;
    }

    @Override
    public Employee findById(int id) {
        for (Employee e : elist) {
            if (e.getPid() == id) {
                return e;
            }
        }
       
        return null; 
    }
}
