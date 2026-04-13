package domain.dto;

public record EmployeeResponseDto(
        Long id,
        String nombre,
        String apellido,
        String segundoApellido,
        String email,
        Double salario
) {

    @Override
    public String toString() {
        return "id: " + id +
                " || Nombre completo: " + nombre + " " +  apellido + " " + segundoApellido +
                " || Email: " + email +
                " || salario: " + salario;
    }
}
