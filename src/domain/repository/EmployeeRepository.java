package domain.repository;

import persistence.model.Employee;

import java.util.List;

public interface EmployeeRepository {
    Employee save(Employee employee);
    List<Employee> getAll();
    Employee getById(long id);
    Employee update(Employee employee);
    void delete(long id);
}
