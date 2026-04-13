package web.exception;

public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(Long id) {
        super("Empleado con el id " + id + " no existe");
    }
}
