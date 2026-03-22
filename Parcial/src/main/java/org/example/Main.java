// Main.java
// Ejecutar con Java 17+. Asegúrate de tener el driver PostgreSQL en el classpath.
// Ajusta DB_URL, DB_USER y DB_PASS si usas credenciales diferentes.
package


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;
import java.util.regex.Pattern;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;

/**
 * Aplicación de escritorio todo-en-uno:
 * - Registro (validaciones regex)
 * - Login
 * - Perfil (muestra datos del usuario logueado)
 * - Guarda datos en PostgreSQL (tabla users)
 * - Contraseña hasheada con PBKDF2WithHmacSHA256
 */
public class Main {

    // --------- CONFIGURACIÓN DE LA BD ----------
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/usuarios.db";
    private static final String DB_USER = "posgrest";
    private static final String DB_PASS = "1234";
    // -----------------------------------------

    public static void main(String[] args) {
        try {
            DB.init();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al inicializar la base de datos:\n" + e.getMessage(),
                    "Error BD", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        SwingUtilities.invokeLater(() -> {
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
        });
    }

    static class DB {
        static {
            try {
                Class.forName("org.postgresql.Driver");
            } catch (ClassNotFoundException ex) {
                JOptionPane.showMessageDialog(null, "Driver de PostgreSQL no encontrado.\nAñade el JAR al classpath.",
                        "Error Crítico", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        }

        public static Connection getConnection() throws SQLException {
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        }

        public static void init() throws SQLException {
            String sql = "CREATE TABLE IF NOT EXISTS users (" +
                    "id SERIAL PRIMARY KEY, " +
                    "nombre VARCHAR(100) NOT NULL, " +
                    "apellido VARCHAR(100) NOT NULL, " +
                    "usuario VARCHAR(50) NOT NULL UNIQUE, " +
                    "password_hash VARCHAR(500) NOT NULL, " +
                    "fecha_nacimiento DATE NOT NULL, " +
                    "ciudad VARCHAR(100) NOT NULL, " +
                    "email VARCHAR(150) NOT NULL UNIQUE, " +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
            try (Connection c = getConnection(); Statement st = c.createStatement()) {
                st.execute(sql);
            }
        }
    }

    static class User {
        private int id;
        private String nombre;
        private String apellido;
        private String usuario;
        private String passwordHash;
        private LocalDate fechaNacimiento;
        private String ciudad;
        private String email;

        public User() {}

        public User(String nombre, String apellido, String usuario, String passwordHash,
                    LocalDate fechaNacimiento, String ciudad, String email) {
            this.nombre = nombre;
            this.apellido = apellido;
            this.usuario = usuario;
            this.passwordHash = passwordHash;
            this.fechaNacimiento = fechaNacimiento;
            this.ciudad = ciudad;
            this.email = email;
        }

        // Getters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getApellido() { return apellido; }
        public void setApellido(String apellido) { this.apellido = apellido; }
        public String getUsuario() { return usuario; }
        public void setUsuario(String usuario) { this.usuario = usuario; }
        public String getPasswordHash() { return passwordHash; }
        public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
        public LocalDate getFechaNacimiento() { return fechaNacimiento; }
        public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
        public String getCiudad() { return ciudad; }
        public void setCiudad(String ciudad) { this.ciudad = ciudad; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    static class UserDAO {
        public boolean save(User u) throws SQLException {
            String sql = "INSERT INTO users (nombre, apellido, usuario, password_hash, fecha_nacimiento, ciudad, email) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (Connection c = DB.getConnection();
                 PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, u.getNombre());
                ps.setString(2, u.getApellido());
                ps.setString(3, u.getUsuario());
                ps.setString(4, u.getPasswordHash());
                ps.setDate(5, Date.valueOf(u.getFechaNacimiento()));
                ps.setString(6, u.getCiudad());
                ps.setString(7, u.getEmail());
                int affected = ps.executeUpdate();
                if (affected == 0) return false;
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) u.setId(rs.getInt(1));
                }
                return true;
            }
        }

        public Optional<User> findByUsername(String username) throws SQLException {
            String sql = "SELECT * FROM users WHERE usuario = ?";
            try (Connection c = DB.getConnection();
                 PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, username);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }
        }

        private User mapRow(ResultSet rs) throws SQLException {
            User u = new User();
            u.setId(rs.getInt("id"));
            u.setNombre(rs.getString("nombre"));
            u.setApellido(rs.getString("apellido"));
            u.setUsuario(rs.getString("usuario"));
            u.setPasswordHash(rs.getString("password_hash"));
            u.setFechaNacimiento(rs.getDate("fecha_nacimiento").toLocalDate());
            u.setCiudad(rs.getString("ciudad"));
            u.setEmail(rs.getString("email"));
            return u;
        }
    }

    static class Validator {
        private static final Pattern NOMBRE_PATTERN = Pattern.compile("^[A-Za-zÁÉÍÓÚáéíóúÑñ ]{2,100}$");
        private static final Pattern USUARIO_PATTERN = Pattern.compile("^[A-Za-z0-9._-]{4,30}$");
        private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        private static final Pattern CIUDAD_PATTERN = Pattern.compile("^[A-Za-zÁÉÍÓÚáéíóúÑñ ]{2,100}$");

        public static void validateNombre(String nombre) {
            if (nombre == null || !NOMBRE_PATTERN.matcher(nombre).matches())
                throw new IllegalArgumentException("Nombre inválido (solo letras y espacios, 2-100 caracteres).");
        }
        public static void validateApellido(String apellido) {
            if (apellido == null || !NOMBRE_PATTERN.matcher(apellido).matches())
                throw new IllegalArgumentException("Apellido inválido.");
        }
        public static void validateUsuario(String usuario) {
            if (usuario == null || !USUARIO_PATTERN.matcher(usuario).matches())
                throw new IllegalArgumentException("Usuario inválido (letras, números, ., _, - ; 4-30 caracteres).");
        }
        public static void validateEmail(String email) {
            if (email == null || !EMAIL_PATTERN.matcher(email).matches())
                throw new IllegalArgumentException("Correo electrónico inválido.");
        }
        public static void validateCiudad(String ciudad) {
            if (ciudad == null || !CIUDAD_PATTERN.matcher(ciudad).matches())
                throw new IllegalArgumentException("Ciudad inválida.");
        }
        public static void validatePassword(String password) {
            if (password == null || password.length() < 6)
                throw new IllegalArgumentException("Contraseña inválida (mínimo 6 caracteres).");
        }
        public static void validateFechaNacimiento(LocalDate fecha) {
            if (fecha == null) throw new IllegalArgumentException("Fecha de nacimiento obligatoria.");
            if (fecha.isAfter(LocalDate.now())) throw new IllegalArgumentException("Fecha de nacimiento inválida.");
            if (Period.between(fecha, LocalDate.now()).getYears() < 13)
                throw new IllegalArgumentException("Debes tener al menos 13 años.");
        }
    }

    static class Crypto {
        private static final String ALGO = "PBKDF2WithHmacSHA256";
        private static final int SALT_BYTES = 16;
        private static final int HASH_BYTES = 32;
        private static final int ITERATIONS = 10000;
        private static final SecureRandom RANDOM = new SecureRandom();

        public static String hash(String password) {
            byte[] salt = new byte[SALT_BYTES];
            RANDOM.nextBytes(salt);
            byte[] hash = pbkdf2(password.toCharArray(), salt, ITERATIONS, HASH_BYTES);
            return ITERATIONS + ":" + Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(hash);
        }

        public static boolean verify(String password, String stored) {
            if (password == null || stored == null) return false;
            try {
                String[] parts = stored.split(":");
                int it = Integer.parseInt(parts[0]);
                byte[] salt = Base64.getDecoder().decode(parts[1]);
                byte[] hash = Base64.getDecoder().decode(parts[2]);
                byte[] test = pbkdf2(password.toCharArray(), salt, it, hash.length);
                return slowEquals(hash, test);
            } catch (Exception e) {
                return false;
            }
        }

        private static byte[] pbkdf2(char[] password, byte[] salt, int iterations, int bytes) {
            try {
                PBEKeySpec spec = new PBEKeySpec(password, salt, iterations, bytes * 8);
                SecretKeyFactory skf = SecretKeyFactory.getInstance(ALGO);
                return skf.generateSecret(spec).getEncoded();
            } catch (NoSuchAlgorithmException | InvalidKeySpecException ex) {
                throw new IllegalStateException("Error al generar hash", ex);
            }
        }

        private static boolean slowEquals(byte[] a, byte[] b) {
            int diff = a.length ^ b.length;
            for (int i = 0; i < Math.min(a.length, b.length); i++) diff |= a[i] ^ b[i];
            return diff == 0;
        }
    }

    static class AuthService {
        private final UserDAO dao = new UserDAO();

        public String register(String nombre, String apellido, String usuario,
                               String password, String passwordConfirm,
                               LocalDate fechaNacimiento, String ciudad, String email) {
            try {
                Validator.validateNombre(nombre);
                Validator.validateApellido(apellido);
                Validator.validateUsuario(usuario);
                Validator.validatePassword(password);
                if (!password.equals(passwordConfirm))
                    throw new IllegalArgumentException("Las contraseñas no coinciden.");
                Validator.validateFechaNacimiento(fechaNacimiento);
                Validator.validateCiudad(ciudad);
                Validator.validateEmail(email);

                if (dao.findByUsername(usuario).isPresent())
                    return "El nombre de usuario ya existe.";

                String hashed = Crypto.hash(password);
                User u = new User(nombre, apellido, usuario, hashed, fechaNacimiento, ciudad, email);
                return dao.save(u) ? "OK" : "Error al guardar en la base de datos.";
            } catch (IllegalArgumentException iae) {
                return "Validación: " + iae.getMessage();
            } catch (SQLException sqle) {
                return "Error BD: " + sqle.getMessage();
            } catch (Exception e) {
                e.printStackTrace();
                return "Error interno: " + e.getMessage();
            }
        }

        public Optional<User> login(String usuario, String password) {
            try {
                Optional<User> maybe = dao.findByUsername(usuario);
                if (maybe.isPresent() && Crypto.verify(password, maybe.get().getPasswordHash())) {
                    return maybe;
                }
                return Optional.empty();
            } catch (SQLException e) {
                e.printStackTrace();
                return Optional.empty();
            }
        }
    }

    // ------------- LOGIN UI -------------
    static class LoginFrame extends JFrame {
        private final AuthService auth = new AuthService();
        private final JTextField tfUsuario = new JTextField(20);
        private final JPasswordField pfPassword = new JPasswordField(20);

        public LoginFrame() {
            setTitle("Inicio de Sesión");
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setSize(380, 220);
            setLocationRelativeTo(null);
            init();
        }

        private void init() {
            JPanel panel = new JPanel(new GridBagLayout());
            GridBagConstraints c = new GridBagConstraints();
            c.insets = new Insets(8, 8, 8, 8);
            c.anchor = GridBagConstraints.WEST;

            c.gridx = 0; c.gridy = 0; panel.add(new JLabel("Usuario:"), c);
            c.gridx = 1; panel.add(tfUsuario, c);
            c.gridx = 0; c.gridy = 1; panel.add(new JLabel("Contraseña:"), c);
            c.gridx = 1; panel.add(pfPassword, c);

            JButton btnLogin = new JButton("Iniciar Sesión");
            JButton btnRegister = new JButton("Crear cuenta");
            c.gridx = 1; c.gridy = 2; panel.add(btnLogin, c);
            c.gridx = 1; c.gridy = 3; panel.add(btnRegister, c);

            btnLogin.addActionListener(e -> onLogin());
            btnRegister.addActionListener(e -> {
                new RegisterFrame().setVisible(true);
            });
            pfPassword.addActionListener(e -> onLogin());

            add(panel);
        }

        private void onLogin() {
            String usuario = tfUsuario.getText().trim();
            String pass = new String(pfPassword.getPassword());
            if (usuario.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Completa todos los campos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Optional<User> user = auth.login(usuario, pass);
            if (user.isPresent()) {
                new ProfileFrame(user.get()).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ------------- REGISTRO UI -------------
    static class RegisterFrame extends JFrame {
        private final AuthService auth = new AuthService();
        private final JTextField tfNombre = new JTextField(20);
        private final JTextField tfApellido = new JTextField(20);
        private final JTextField tfUsuario = new JTextField(20);
        private final JPasswordField pfPassword = new JPasswordField(20);
        private final JPasswordField pfConfirm = new JPasswordField(20);
        private final JTextField tfFecha = new JTextField(10);
        private final JTextField tfCiudad = new JTextField(20);
        private final JTextField tfEmail = new JTextField(25);

        public RegisterFrame() {
            setTitle("Registro de Usuario");
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setSize(480, 480);
            setLocationRelativeTo(null);
            init();
        }

        private void init() {
            JPanel panel = new JPanel(new GridBagLayout());
            GridBagConstraints c = new GridBagConstraints();
            c.insets = new Insets(6, 6, 6, 6);
            c.anchor = GridBagConstraints.WEST;

            int y = 0;
            addField(panel, c, y++, "Nombre:", tfNombre);
            addField(panel, c, y++, "Apellido:", tfApellido);
            addField(panel, c, y++, "Usuario:", tfUsuario);
            addField(panel, c, y++, "Contraseña:", pfPassword);
            addField(panel, c, y++, "Confirmar:", pfConfirm);
            addField(panel, c, y++, "Fecha Nac (yyyy-MM-dd):", tfFecha);
            addField(panel, c, y++, "Ciudad:", tfCiudad);
            addField(panel, c, y++, "Correo:", tfEmail);

            JButton btnRegister = new JButton("Registrar");
            c.gridx = 1; c.gridy = y; panel.add(btnRegister, c);
            btnRegister.addActionListener(e -> onRegister());

            add(panel);
        }

        private void addField(JPanel p, GridBagConstraints c, int y, String label, Component comp) {
            c.gridx = 0; c.gridy = y; p.add(new JLabel(label), c);
            c.gridx = 1; p.add(comp, c);
        }

        private void onRegister() {
            try {
                String nombre = tfNombre.getText().trim();
                String apellido = tfApellido.getText().trim();
                String usuario = tfUsuario.getText().trim();
                String pass = new String(pfPassword.getPassword());
                String passc = new String(pfConfirm.getPassword());
                String fechaStr = tfFecha.getText().trim();
                String ciudad = tfCiudad.getText().trim();
                String email = tfEmail.getText().trim();

                if (nombre.isEmpty() || apellido.isEmpty() || usuario.isEmpty() ||
                        pass.isEmpty() || fechaStr.isEmpty() || ciudad.isEmpty() || email.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Faltan datos", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                LocalDate fecha = LocalDate.parse(fechaStr);
                Validator.validateNombre(nombre);
                Validator.validateApellido(apellido);
                Validator.validateUsuario(usuario);
                Validator.validatePassword(pass);
                if (!pass.equals(passc)) throw new IllegalArgumentException("Las contraseñas no coinciden.");
                Validator.validateFechaNacimiento(fecha);
                Validator.validateCiudad(ciudad);
                Validator.validateEmail(email);

                String result = auth.register(nombre, apellido, usuario, pass, passc, fecha, ciudad, email);
                if ("OK".equals(result)) {
                    JOptionPane.showMessageDialog(this, "¡Registro exitoso! Ahora inicia sesión.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, result, "Error de Registro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ------------- PERFIL UI -------------
    static class ProfileFrame extends JFrame {
        public ProfileFrame(User user) {
            setTitle("Perfil de Usuario");
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setSize(420, 300);
            setLocationRelativeTo(null);

            JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            panel.add(new JLabel("Nombre: " + user.getNombre() + " " + user.getApellido()));
            panel.add(new JLabel("Usuario: " + user.getUsuario()));
            panel.add(new JLabel("Correo: " + user.getEmail()));
            panel.add(new JLabel("Fecha Nacimiento: " + user.getFechaNacimiento()));
            panel.add(new JLabel("Ciudad: " + user.getCiudad()));

            JButton btnLogout = new JButton("Cerrar Sesión");
            btnLogout.addActionListener(e -> {
                dispose();
                new LoginFrame().setVisible(true);
            });

            setLayout(new BorderLayout());
            add(panel, BorderLayout.CENTER);
            add(btnLogout, BorderLayout.SOUTH);
        }
    }
}