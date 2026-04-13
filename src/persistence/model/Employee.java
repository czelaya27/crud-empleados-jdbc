package persistence.model;

public class Employee {
    private Long id;
    final private String nombre;
    final private String apellido;
    final private String segundoApellido;
    final private String email;
    final private double salario;

    public Employee(String nombre, String apellido, String segundoApellido, String email, double salario) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.segundoApellido = segundoApellido;
        this.email = email;
        this.salario = salario;
    }

    public Employee(Long id, String nombre, String apellido, String segundoApellido, String email, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.segundoApellido = segundoApellido;
        this.email = email;
        this.salario = salario;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public String getEmail() {
        return email;
    }

    public double getSalario() {
        return salario;
    }
}
