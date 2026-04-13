import domain.dto.EmployeeRequestDto;
import domain.dto.EmployeeResponseDto;
import domain.repository.EmployeeRepository;
import domain.service.EmployeeService;
import persistence.EmployeeEntityRepository;
import persistence.crud.EmployeeDao;
import utils.InputUtils;
import utils.ScannerUtils;
import web.controller.EmployeeController;
import web.exception.EmployeeNotFoundException;

import java.util.List;

public class Main {
    public static final int AGREGAR = 1;
    public static final int LISTAR = 2;
    public static final int POR_ID = 3;
    public static final int ACTUALIZAR_EMPLEADO = 4;
    public static final int ELIMINAR_EMPLEADO = 5;
    public static final int SALIR = 8;
    public static void main(String[] args) {

        EmployeeDao employeeDao = new EmployeeDao();
        EmployeeRepository employeeRepository = new EmployeeEntityRepository(employeeDao);
        EmployeeService employeeService = new EmployeeService(employeeRepository);
        EmployeeController employeeController = new EmployeeController(employeeService);

        while(true){
            int opcionElegida = ScannerUtils.capturarNumero("""
                    Ingrese una de las siguiente opciones:
                    1. Agregar empleado
                    2. Listar empleados
                    3. Obtener empleado por id
                    4. Actualizar empleado
                    5. Eliminar empleado
                    8. Salir
                    """);
            switch (opcionElegida){
                case AGREGAR -> {
                    String nombre = ScannerUtils.capturarTexto("Nombre del empleado");
                    String apellido = ScannerUtils.capturarTexto("Apellido del empleado");
                    String segundoApellido = ScannerUtils.capturarTexto("Segundo apellido del empleado");
                    String email = ScannerUtils.capturarTexto("Email del empleado");
                    double salario = ScannerUtils.capturarDouble("Salario del empleado");

                    EmployeeRequestDto requestDto = new EmployeeRequestDto(
                            nombre,
                            apellido,
                            segundoApellido,
                            email,
                            salario
                    );

                    EmployeeResponseDto employeeResponseDto = employeeController.create(requestDto);

                    System.out.println(employeeResponseDto);

                }
                case LISTAR -> {
                    List<EmployeeResponseDto> employeeResponseDto = employeeController.getAll();
                    employeeResponseDto.forEach(System.out::println);
                }
                case POR_ID -> {
                    Long id = ScannerUtils.capturarLong("Ingresa el id del empleado a buscar");
                    try {
                        System.out.println(employeeController.getById(id));
                    } catch (EmployeeNotFoundException e) {
                        System.out.println(e.getMessage());
                    } catch (RuntimeException e) {
                        System.out.println("Ocurrió un error inesperado: " + e.getMessage());
                    }
                }
                case ACTUALIZAR_EMPLEADO -> {
                    Long id = ScannerUtils.capturarLong("Ingrese el id del empleado a actualizar");
                    try {
                        String nombre = InputUtils.normalizarTexto(ScannerUtils.capturarTexto("Actualizar nombre del empleado"));
                        String apellido = InputUtils.normalizarTexto(ScannerUtils.capturarTexto("Actualizar apellido del empleado"));
                        String segundoApellido = InputUtils.normalizarTexto(ScannerUtils.capturarTexto("Actualizar segundo apellido del empleado"));
                        String email = InputUtils.normalizarTexto(ScannerUtils.capturarEmail("Actualizar email del empleado"));
                        Double salario = ScannerUtils.capturarDoubleOpcional("Actualizar salario del empleado");

                        EmployeeRequestDto requestDto = new EmployeeRequestDto(
                                nombre,
                                apellido,
                                segundoApellido,
                                email,
                                salario
                        );

                        EmployeeResponseDto employeeResponseDto = employeeController.update(id,requestDto);
                        System.out.println(employeeResponseDto);
                    } catch (EmployeeNotFoundException e) {
                        System.out.println(e.getMessage());
                    } catch (RuntimeException e) {
                        System.out.println("Ocurrió un error inesperado: " + e.getMessage());
                    }
                }
                case ELIMINAR_EMPLEADO -> {
                    Long id = ScannerUtils.capturarLong("Ingresa el id del empleado a eliminar");
                    try {
                        employeeController.delete(id);
                    } catch (EmployeeNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case SALIR -> System.exit(0);
                default -> System.out.println(opcionElegida + " no es un opción en el menu");
            }
        }
    }
}