import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Empleado empleado = new Empleado();
        empleado.CalcularSalario();
        EmpleadoHoras horas = new EmpleadoHoras();
        Empleadofijo fijo = new Empleadofijo();

        Scanner sc = new Scanner(System.in);
        int n;
        String opcion;

        do {
            System.out.println("\nIngrese qué tipo de empleado quiere consultar y diligenciar:");
            System.out.println("---------------");
            System.out.println("1 - Empleado por horas");
            System.out.println("2 - Empleado fijo");
            System.out.println("0 - Salir");
            n = sc.nextInt();

            switch (n) {
                case 1 -> {
                    horas.DatosHoras();
                    horas.ImprimirHoras();
                }
                case 2 -> {
                    fijo.DatosFijo();
                    fijo.ImprimirFijo();
                }
                case 0 -> {
                    System.out.println("Saliendo del sistema...");
                }
                default -> {
                    System.out.println("Opción no permitida");
                }
            }

            if (n != 0) {
                System.out.println("\n¿Desea realizar otra consulta? (s/n): ");
                opcion = sc.next();
            } else {
                opcion = "n";
            }

        } while (opcion.equalsIgnoreCase("s"));

        System.out.println("Programa finalizado.");
    }
}