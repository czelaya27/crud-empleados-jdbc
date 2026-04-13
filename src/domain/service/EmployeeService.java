package domain.service;

import domain.dto.EmployeeRequestDto;
import domain.dto.EmployeeResponseDto;
import domain.repository.EmployeeRepository;
import persistence.model.Employee;

import java.util.List;

public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeResponseDto saveEmployee(EmployeeRequestDto employeeRequestDto){
        Employee employee = new Employee(
                employeeRequestDto.nombre(),
                employeeRequestDto.apellido(),
                employeeRequestDto.segundoApellido(),
                employeeRequestDto.email(),
                employeeRequestDto.salario()
        );

        Employee savedEmployee = this.employeeRepository.save(employee);

        return new EmployeeResponseDto(
                savedEmployee.getId(),
                savedEmployee.getNombre(),
                savedEmployee.getApellido(),
                savedEmployee.getSegundoApellido(),
                savedEmployee.getEmail(),
                savedEmployee.getSalario()
        );
    }

    public List<EmployeeResponseDto> getAllEmployees(){
        List<Employee> employees = this.employeeRepository.getAll();
        return employees.stream()
                .map( employee -> new EmployeeResponseDto(
                        employee.getId(),
                        employee.getNombre(),
                        employee.getApellido(),
                        employee.getSegundoApellido(),
                        employee.getEmail(),
                        employee.getSalario()
                ))
                .toList();
    }

    public EmployeeResponseDto getById(Long id){
        Employee employee = this.employeeRepository.getById(id);
        return new EmployeeResponseDto(
                employee.getId(),
                employee.getNombre(),
                employee.getApellido(),
                employee.getSegundoApellido(),
                employee.getEmail(),
                employee.getSalario()
        );
    }

    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto){
        Employee currentEmployee = employeeRepository.getById(id);

        Employee employeeToUpdate = new Employee(
                currentEmployee.getId(),
                employeeRequestDto.nombre() != null ? employeeRequestDto.nombre() : currentEmployee.getNombre(),
                employeeRequestDto.apellido() != null ? employeeRequestDto.apellido() : currentEmployee.getApellido(),
                employeeRequestDto.segundoApellido() != null ? employeeRequestDto.segundoApellido() : currentEmployee.getSegundoApellido(),
                employeeRequestDto.email() != null ? employeeRequestDto.email() : currentEmployee.getEmail(),
                employeeRequestDto.salario() != null ? employeeRequestDto.salario() : currentEmployee.getSalario()
        );

        System.out.println("employeeToUpdate: " + employeeToUpdate);

        Employee updatedEmployee = this.employeeRepository.update(employeeToUpdate);

        return new EmployeeResponseDto(
                updatedEmployee.getId(),
                updatedEmployee.getNombre(),
                updatedEmployee.getApellido(),
                updatedEmployee.getSegundoApellido(),
                updatedEmployee.getEmail(),
                updatedEmployee.getSalario()
        );
    }

    public void deleteEmployee(Long id){
        Employee currentEmployee = employeeRepository.getById(id);
        this.employeeRepository.delete(currentEmployee.getId());
    }
}
