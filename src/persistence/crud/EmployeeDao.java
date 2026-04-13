package persistence.crud;

import config.DataBaseConfig;
import persistence.model.Employee;
import web.exception.EmployeeNotFoundException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDao {

    public Employee save(Employee employee){
        PreparedStatement myStatement;
        try {
            Connection conn = DataBaseConfig.getConnection();
            String sql = ("INSERT INTO employees (first_name, pa_surname, ma_surname, email, salary) VALUES (?,?,?,?,?)");
            myStatement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            myStatement.setString(1, employee.getNombre());
            myStatement.setString(2, employee.getApellido());
            myStatement.setString(3, employee.getSegundoApellido());
            myStatement.setString(4, employee.getEmail());
            myStatement.setDouble(5, employee.getSalario());
            int affectedRows = myStatement.executeUpdate();

            if (affectedRows == 0) {
                throw new RuntimeException("No se pudo guardar la persona");
            }

            try (ResultSet generatedKeys = myStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    employee.setId(generatedKeys.getLong(1));
                } else {
                    throw new RuntimeException("No se generó el id");
                }
            }
            return employee;
        } catch ( Exception e){
            throw new RuntimeException(e);
        }
    }

    public List<Employee> getAll(){
        List<Employee> employees = new ArrayList<>();

        try (
                Connection conn = DataBaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement("SELECT * FROM employees");
                ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                Employee employee = new Employee(
                        rs.getLong("id"),
                        rs.getString("first_name"),
                        rs.getString("pa_surname"),
                        rs.getString("ma_surname"),
                        rs.getString("email"),
                        rs.getDouble("salary")
                );
                employees.add(employee);
            }
            return employees;
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    public Employee getById(long id){
        try {
            Connection conn = DataBaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM employees WHERE id = ?");
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                throw new EmployeeNotFoundException(id);
            }
            return new Employee(
                    rs.getLong("id"),
                    rs.getString("first_name"),
                    rs.getString("pa_surname"),
                    rs.getString("ma_surname"),
                    rs.getString("email"),
                    rs.getDouble("salary")
            );

        } catch (EmployeeNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Employee update(Employee employee) {
        String sql = """
            UPDATE employees
            SET first_name = ?, pa_surname = ?, ma_surname = ?, email = ?, salary = ?
            WHERE id = ?
            """;

        try {
            Connection conn = DataBaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, employee.getNombre());
            ps.setString(2, employee.getApellido());
            ps.setString(3, employee.getSegundoApellido());
            ps.setString(4, employee.getEmail());
            ps.setDouble(5, employee.getSalario());
            ps.setLong(6, employee.getId());
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new EmployeeNotFoundException(employee.getId());
            }
            return employee;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el empleado con id: " + employee.getId(), e);
        }
    }

    public void delete(long id) {
        String sql = "DELETE FROM employees WHERE id = ?";

        try {
            Connection conn = DataBaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected == 0) {
                throw new EmployeeNotFoundException(id);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el empleado con id: " + id, e);
        }
    }
}
