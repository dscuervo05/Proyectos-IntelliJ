import java.security.MessageDigest;
import java.util.*;
import java.util.regex.Pattern;

public class Main {

    ArrayList<String> User = new ArrayList<>();
    ArrayList<String> Passwords = new ArrayList<>();


    protected static String encriptarSHA256(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(input.getBytes("UTF-8"));

        // Convertir a texto hexadecimal
        StringBuilder hexString = new StringBuilder();
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }

    public void CrearUsuario() throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el nombre del usuario a crear:");
        String nombre = sc.nextLine();

        System.out.println("\nIngrese una contraseña");
        System.out.println("Debe tener al menos:");
        System.out.println("- 8 caracteres");
        System.out.println("- Una mayúscula");
        System.out.println("- Una minúscula");
        System.out.println("- Un número");
        System.out.println("- Un símbolo especial (@$!%*?&)\n");

        String password = sc.nextLine();

        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";

        if (!Pattern.matches(regex, password)) {
            throw new Exception("Contraseña no válida, inténtelo de nuevo.");
        }

        String passwordEncriptada = encriptarSHA256(password);

        User.add(nombre);
        Passwords.add(passwordEncriptada);

        System.out.println(" Usuario creado correctamente.\n");
    }

    public void IniciarSesion() throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el nombre del usuario:");
        String nombre = sc.nextLine();

        System.out.println("Ingrese la contraseña:");
        String password = sc.nextLine();


        String passwordEncriptada = encriptarSHA256(password);

        int index = User.indexOf(nombre);

        if (index != -1 && Passwords.get(index).equals(passwordEncriptada)) {
            System.out.println(" Inicio de sesión exitoso!");
        } else {
            System.out.println(" Usuario y/o contraseña incorrectos.\n");
        }
    }
    
    public static void main(String[] args) {
        Main app = new Main();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("=== MENÚ ===");
            System.out.println("1. Crear usuario");
            System.out.println("2. Iniciar sesión");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            try {
                switch (opcion) {
                    case 1:
                        app.CrearUsuario();
                        break;
                    case 2:
                        app.IniciarSesion();
                        break;
                    case 3:
                        System.out.println(" Saliendo del programa");
                        return;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println(" Error: " + e.getMessage() + "\n");
            }
        }
    }
}
