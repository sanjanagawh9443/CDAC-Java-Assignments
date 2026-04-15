

package model;

import java.util.List;

public interface EmployeeDao {
    boolean save(Employee e);
    List<Employee> findAll();
    Employee findById(int id);
}
