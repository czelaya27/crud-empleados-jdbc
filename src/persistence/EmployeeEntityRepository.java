package persistence;

import domain.repository.EmployeeRepository;
import persistence.crud.EmployeeDao;
import persistence.model.Employee;

import java.util.List;

public class EmployeeEntityRepository implements EmployeeRepository {
    private final EmployeeDao employeeDao;

    public EmployeeEntityRepository(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    @Override
    public Employee save(Employee employee) {
        return this.employeeDao.save(employee);
    }

    @Override
    public List<Employee> getAll() {
        return this.employeeDao.getAll();
    }

    @Override
    public Employee getById(long id) {
        return this.employeeDao.getById(id);
    }

    @Override
    public Employee update(Employee employee) {
        return this.employeeDao.update(employee);
    }

    @Override
    public void delete(long id) {
        this.employeeDao.delete(id);
    }
}
