package domain.dto;

public record EmployeeRequestDto(
        String nombre,
        String apellido,
        String segundoApellido,
        String email,
        Double salario
) {
}
