import java.util.*;
import java.util.regex.*;
import java.time.*;

class Persona {
    protected String nombre;
    protected String cedula;
    protected String celular;
    protected String ciudad;
    protected LocalDate fechaNacimiento;
    protected List<Prestamo> prestamos;

    public Persona(String nombre, String cedula, String celular, String ciudad, String fechaNacimiento) throws Exception {
        if (!Pattern.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{2,50}$", nombre))
            throw new Exception("Nombre inválido. Solo letras y espacios.");
        if (!Pattern.matches("^\\d{6,10}$", cedula))
            throw new Exception("Cédula inválida. Debe contener entre 6 y 10 dígitos.");
        if (!Pattern.matches("^3\\d{9}$", celular))
            throw new Exception("Celular inválido. Debe comenzar por 3 y tener 10 dígitos.");
        if (!Pattern.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{2,50}$", ciudad))
            throw new Exception("Ciudad inválida. Solo letras y espacios.");
        if (!Pattern.matches("^\\d{4}-\\d{2}-\\d{2}$", fechaNacimiento))
            throw new Exception("Formato de fecha inválido. Use YYYY-MM-DD.");


        this.nombre = nombre;
        this.cedula = cedula;
        this.celular = celular;
        this.ciudad = ciudad;
        this.fechaNacimiento = LocalDate.parse(fechaNacimiento);
        this.prestamos = new ArrayList<>();
    }

    public void solicitarPrestamo(Banco banco, double monto, int plazoMeses) {
        try {
            Prestamo nuevo = new Prestamo(this, banco, monto, plazoMeses);
            prestamos.add(nuevo);
            System.out.println(" Préstamo solicitado exitosamente en " + banco.getNombre());
        } catch (Exception e) {
            System.out.println(" Error al solicitar préstamo: " + e.getMessage());
        }
    }

    public void mostrarInformacion() {
        System.out.println("\n=== Información de la persona ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Cédula: " + cedula);
        System.out.println("Celular: " + celular);
        System.out.println("Ciudad: " + ciudad);
        System.out.println("Fecha de nacimiento: " + fechaNacimiento);
        System.out.println("Cantidad de préstamos solicitados: " + prestamos.size());
        for (Prestamo p : prestamos) {
            p.mostrarDetalles();
        }
    }
}

class PersonaNatural extends Persona {
    public PersonaNatural(String nombre, String cedula, String celular, String ciudad, String fechaNacimiento) throws Exception {
        super(nombre, cedula, celular, ciudad, fechaNacimiento);
    }

    @Override
    public void solicitarPrestamo(Banco banco, double monto, int plazoMeses) {
        try {
            if (monto > 2_000_000)
                throw new Exception("El monto máximo para persona natural es de $2,000,000.");
            if (plazoMeses > 12)
                throw new Exception("El plazo máximo para persona natural es de 12 meses.");
            super.solicitarPrestamo(banco, monto, plazoMeses);
        } catch (Exception e) {
            System.out.println(" No se pudo procesar el préstamo: " + e.getMessage());
        }
    }
}

class PersonaJuridica extends Persona {

    public PersonaJuridica(String nombre, String cedula, String celular, String ciudad, String fechaNacimiento, double sueldoMensual) throws Exception {
        super(nombre, cedula, celular, ciudad, fechaNacimiento);
        if (sueldoMensual <= 0)
            throw new Exception("El sueldo mensual debe ser mayor que 0.");
    }

    @Override
    public void solicitarPrestamo(Banco banco, double monto, int plazoMeses) {
        try {
            // Ya no usamos atributo sueldoMensual aquí, solo validaciones generales
            if (monto > 3_000_000)
                throw new Exception("Para préstamos mayores a $3,000,000, debe demostrar solvencia suficiente.");
            if (plazoMeses > 24)
                throw new Exception("El plazo máximo para persona jurídica es de 24 meses.");
            super.solicitarPrestamo(banco, monto, plazoMeses);
        } catch (Exception e) {
            System.out.println("⚠ No se pudo procesar el préstamo: " + e.getMessage());
        }
    }
}

class Banco {
    private String nombre;
    private double tasaInteres;

    public Banco(String nombre, double tasaInteres) throws Exception {
        if (!Pattern.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{2,50}$", nombre))
            throw new Exception("Nombre de banco inválido.");
        if (tasaInteres <= 0)
            throw new Exception("La tasa de interés debe ser mayor que 0.");
        this.nombre = nombre;
        this.tasaInteres = tasaInteres;
    }

    public String getNombre() { return nombre; }
    public double getTasaInteres() { return tasaInteres; }

    public void mostrarInfo() {
        System.out.println("Banco: " + nombre + " | Tasa de interés: " + tasaInteres + "%");
    }
}

class Prestamo {
    private Persona persona;
    private Banco banco;
    private double monto;
    private int plazoMeses;
    private double tasaInteres;
    private double totalAPagar;

    public Prestamo(Persona persona, Banco banco, double monto, int plazoMeses) throws Exception {
        if (monto <= 0)
            throw new Exception("El monto del préstamo debe ser mayor que 0.");
        if (plazoMeses <= 0)
            throw new Exception("El plazo debe ser mayor que 0.");
        this.persona = persona;
        this.banco = banco;
        this.monto = monto;
        this.plazoMeses = plazoMeses;
        this.tasaInteres = banco.getTasaInteres();
        this.totalAPagar = calcularTotal();
    }

    private double calcularTotal() {
        return monto + (monto * (tasaInteres / 100) * (plazoMeses / 12.0));
    }

    public void mostrarDetalles() {
        System.out.println("\n--- Detalles del préstamo ---");
        System.out.println("Banco: " + banco.getNombre());
        System.out.println("Monto: $" + monto);
        System.out.println("Plazo: " + plazoMeses + " meses");
        System.out.println("Tasa de interés: " + tasaInteres + "%");
        System.out.println("Total a pagar: $" + String.format("%.2f", totalAPagar));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            String continuar;

            do {
                System.out.println("\nSeleccione el tipo de razón social para el préstamo:");
                System.out.println("1 - Persona Natural");
                System.out.println("2 - Persona Jurídica");

                int opcion = 0;
                while (true) {
                    try {
                        System.out.print("Opción: ");
                        opcion = Integer.parseInt(sc.nextLine());
                        if (opcion != 1 && opcion != 2)
                            throw new Exception("Debe elegir 1 o 2.");
                        break;
                    } catch (Exception e) {
                        System.out.println("x" + e.getMessage());
                    }
                }

                // === Captura validada de datos ===
                String nombre, cedula, celular, ciudad, fecha;
                while (true) {
                    System.out.print("Ingrese nombre: ");
                    nombre = sc.nextLine();
                    if (Pattern.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{2,50}$", nombre)) break;
                    System.out.println("⚠️ Nombre inválido. Solo letras y espacios (2-50 caracteres).");
                }

                while (true) {
                    System.out.print("Ingrese cédula: ");
                    cedula = sc.nextLine();
                    if (Pattern.matches("^\\d{6,10}$", cedula)) break;
                    System.out.println(" Cédula inválida. Debe contener entre 6 y 10 dígitos.");
                }

                while (true) {
                    System.out.print("Ingrese celular: ");
                    celular = sc.nextLine();
                    if (Pattern.matches("^3\\d{9}$", celular)) break;
                    System.out.println(" Celular inválido. Debe comenzar por 3 y tener 10 dígitos.");
                }

                while (true) {
                    System.out.print("Ingrese ciudad: ");
                    ciudad = sc.nextLine();
                    if (Pattern.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{2,50}$", ciudad)) break;
                    System.out.println(" Ciudad inválida. Solo letras y espacios.");
                }

                while (true) {
                    System.out.print("Ingrese fecha de nacimiento (YYYY-MM-DD): ");
                    fecha = sc.nextLine();
                    if (Pattern.matches("^\\d{4}-\\d{2}-\\d{2}$", fecha)) break;
                    System.out.println(" Fecha inválida. Use formato YYYY-MM-DD.");
                }

                Persona persona;

                if (opcion == 1) {
                    persona = new PersonaNatural(nombre, cedula, celular, ciudad, fecha);
                } else {
                    double sueldo = 0;
                    while (true) {
                        try {
                            System.out.print("Ingrese su sueldo neto mensual: ");
                            sueldo = Double.parseDouble(sc.nextLine());
                            if (sueldo <= 0) throw new Exception();
                            break;
                        } catch (Exception e) {
                            System.out.println(" Ingrese un valor válido mayor que 0.");
                        }
                    }
                    persona = new PersonaJuridica(nombre, cedula, celular, ciudad, fecha, sueldo);
                }

                // === CREAR BANCOS ===
                Banco banco1 = new Banco("Bancolombia", 8.5);
                Banco banco2 = new Banco("Davivienda", 7.2);
                Banco banco3 = new Banco("BBVA", 9.0);
                List<Banco> bancos = Arrays.asList(banco1, banco2, banco3);

                System.out.println("\nBancos disponibles:");
                for (int i = 0; i < bancos.size(); i++) {
                    System.out.println((i + 1) + ". " + bancos.get(i).getNombre() + " - Tasa: " + bancos.get(i).getTasaInteres() + "%");
                }

                int seleccionBanco = 0;
                while (true) {
                    try {
                        System.out.print("\nSeleccione el número del banco: ");
                        seleccionBanco = Integer.parseInt(sc.nextLine());
                        if (seleccionBanco < 1 || seleccionBanco > bancos.size())
                            throw new Exception("Número de banco no válido.");
                        break;
                    } catch (Exception e) {
                        System.out.println("x" + e.getMessage());
                    }
                }

                Banco bancoElegido = bancos.get(seleccionBanco - 1);

                double monto = 0;
                while (true) {
                    try {
                        System.out.print("Ingrese el monto del préstamo: ");
                        monto = Double.parseDouble(sc.nextLine());
                        if (monto <= 0) throw new Exception();
                        break;
                    } catch (Exception e) {
                        System.out.println(" Monto inválido. Ingrese un número mayor que 0.");
                    }
                }

                int plazo = 0;
                while (true) {
                    try {
                        System.out.print("Ingrese el plazo en meses: ");
                        plazo = Integer.parseInt(sc.nextLine());
                        if (plazo <= 0) throw new Exception();
                        break;
                    } catch (Exception e) {
                        System.out.println(" Plazo inválido. Ingrese un número mayor que 0.");
                    }
                }

                persona.solicitarPrestamo(bancoElegido, monto, plazo);
                persona.mostrarInformacion();

                System.out.print("\n¿Desea registrar otra persona? (s/n): ");
                continuar = sc.nextLine();

            } while (continuar.equalsIgnoreCase("s"));

            System.out.println("\nPrograma finalizado. Gracias por usar el sistema.");
        } catch (Exception e) {
            System.out.println("\n⚠️ Error inesperado: " + e.getMessage());
        }
    }
}
