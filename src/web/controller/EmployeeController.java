package web.controller;

import domain.dto.EmployeeRequestDto;
import domain.dto.EmployeeResponseDto;
import domain.service.EmployeeService;

import java.util.List;

public class EmployeeController {

        private final EmployeeService employeeService;

        public EmployeeController(EmployeeService employeeService){
            this.employeeService = employeeService;
        }

        public EmployeeResponseDto create(EmployeeRequestDto employeeRequestDto) {
            try {
                EmployeeResponseDto employeeResponseDto = this.employeeService.saveEmployee(employeeRequestDto);
                System.out.println("Empleado guardado exitosamente");
                return employeeResponseDto;
            } catch (Exception ex){
                throw new RuntimeException(ex);
            }
        }

        public List<EmployeeResponseDto> getAll() {
            try {
                return this.employeeService.getAllEmployees();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        public EmployeeResponseDto getById(Long id) {
            return this.employeeService.getById(id);
        }

        public EmployeeResponseDto update(Long id, EmployeeRequestDto employeeRequestDto) {
            return this.employeeService.updateEmployee(id, employeeRequestDto);
        }

        public void delete(Long id) {
            this.employeeService.deleteEmployee(id);
        }

    }

