package utils;

import java.time.LocalDate;
import java.util.Scanner;

public class ScannerUtils {
    public static final Scanner SCANNER = new Scanner(System.in);

    public static String capturarTexto(String mensaje) {
        System.out.println(mensaje + ": ");
        return SCANNER.nextLine();
    }

    public static int capturarNumero(String mensaje) {
        System.out.println(mensaje + ": ");

        //validar que sea un dato entero
        while (!SCANNER.hasNextInt()) {
            System.out.println("Dato no aceptado, tiene que ser un calor entero." + mensaje + ": ");
            // Descartar entrada
            SCANNER.next();
        }
        return Integer.parseInt(SCANNER.nextLine());
    }

    public static double capturarDouble(String mensaje) {
        System.out.println(mensaje + ": ");
        return Double.parseDouble(SCANNER.nextLine());
    }

    public static Double capturarDoubleOpcional(String mensaje) {
        System.out.print(mensaje + " (dejar vacío para no actualizar): ");
        String valor = SCANNER.nextLine().trim();

        if (valor.isEmpty()) {
            return null;
        }

        try {
            return Double.parseDouble(valor);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Debe ingresar un número válido");
        }
    }

    public static LocalDate capturarDate(String mensaje) {
        System.out.println(mensaje + ": ");
        return LocalDate.parse(SCANNER.nextLine());
    }

    public static Long capturarLong(String mensaje) {
        System.out.println(mensaje + ": ");
        return Long.parseLong(SCANNER.nextLine());
    }

    public static String capturarEmail(String mensaje) {
        while (true) {
            System.out.println(mensaje + ": ");
            String email = SCANNER.nextLine();

            if (email.isEmpty()) {
                return null;
            }

            if (email.contains("@")) {
                return email;
            }

            System.out.println("Correo inválido, debe contener @");
        }
    }
}
