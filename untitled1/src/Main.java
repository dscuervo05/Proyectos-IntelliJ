import javax.swing.*;
import java.awt.*;
import java.util.*;

public class VisualizadorGrafos extends JPanel {

    // Clase interna para representar una arista
    static class Arista {
        String origen, destino;
        int peso;
        boolean dirigido;
        boolean ponderado;

        Arista(String o, String d, int p, boolean dir, boolean pon) {
            origen = o;
            destino = d;
            peso = p;
            dirigido = dir;
            ponderado = pon;
        }
    }

    private final java.util.List<String> vertices;
    private final java.util.List<Arista> aristas;
    private final String tipo;

    public VisualizadorGrafos(String tipo, java.util.List<String> vertices, java.util.List<Arista> aristas) {
        this.tipo = tipo;
        this.vertices = vertices;
        this.aristas = aristas;
        setPreferredSize(new Dimension(600, 400));
        setBackground(new Color(10, 25, 50));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Tipo de Grafo: " + tipo, 20, 30);

        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(2));
        g2.setFont(new Font("Arial", Font.PLAIN, 14));

        // Posiciones circulares para los vértices
        int n = vertices.size();
        int radius = 120;
        int centerX = 300, centerY = 200;

        Map<String, Point> posiciones = new HashMap<>();
        for (int i = 0; i < n; i++) {
            double angle = 2 * Math.PI * i / n;
            int x = (int) (centerX + radius * Math.cos(angle));
            int y = (int) (centerY + radius * Math.sin(angle));
            posiciones.put(vertices.get(i), new Point(x, y));
        }

        // Dibujar aristas
        for (Arista a : aristas) {
            Point p1 = posiciones.get(a.origen);
            Point p2 = posiciones.get(a.destino);

            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(p1.x, p1.y, p2.x, p2.y);

            // Si es ponderado, muestra el peso
            if (a.ponderado) {
                int pesoX = (p1.x + p2.x) / 2;
                int pesoY = (p1.y + p2.y) / 2;
                g2.setColor(Color.YELLOW);
                g2.drawString(String.valueOf(a.peso), pesoX, pesoY);
            }

            // Si es dirigido, dibuja una flecha
            if (a.dirigido) {
                double dx = p2.x - p1.x;
                double dy = p2.y - p1.y;
                double angle = Math.atan2(dy, dx);
                int arrowSize = 10;
                int xArrow = (int) (p2.x - arrowSize * Math.cos(angle - Math.PI / 6));
                int yArrow = (int) (p2.y - arrowSize * Math.sin(angle - Math.PI / 6));
                g2.setColor(Color.RED);
                g2.drawLine(p2.x, p2.y, xArrow, yArrow);
                xArrow = (int) (p2.x - arrowSize * Math.cos(angle + Math.PI / 6));
                yArrow = (int) (p2.y - arrowSize * Math.sin(angle + Math.PI / 6));
                g2.drawLine(p2.x, p2.y, xArrow, yArrow);
            }
        }

        // Dibujar vértices
        for (String v : vertices) {
            Point p = posiciones.get(v);
            g2.setColor(new Color(0, 200, 255));
            g2.fillOval(p.x - 20, p.y - 20, 40, 40);
            g2.setColor(Color.BLACK);
            g2.drawOval(p.x - 20, p.y - 20, 40, 40);
            g2.setColor(Color.WHITE);
            g2.drawString(v, p.x - 5, p.y + 5);
        }
    }

    // Crear una ventana con el panel
    public static void mostrarGrafo(String tipo, java.util.List<String> vertices, java.util.List<Arista> aristas) {
        JFrame ventana = new JFrame("Visualizador de Grafos");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.add(new VisualizadorGrafos(tipo, vertices, aristas));
        ventana.pack();
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }

    public static void main(String[] args) {
        // Vértices comunes
        java.util.List<String> vertices = Arrays.asList("A", "B", "C", "D");

        // Ejemplo 1: No Dirigido
        java.util.List<Arista> noDirigido = Arrays.asList(
                new Arista("A", "B", 0, false, false),
                new Arista("A", "C", 0, false, false),
                new Arista("B", "D", 0, false, false)
        );
        mostrarGrafo("No Dirigido", vertices, noDirigido);

        // Ejemplo 2: Dirigido
        java.util.List<Arista> dirigido = Arrays.asList(
                new Arista("A", "B", 0, true, false),
                new Arista("B", "C", 0, true, false),
                new Arista("C", "D", 0, true, false)
        );
        mostrarGrafo("Dirigido", vertices, dirigido);

        // Ejemplo 3: Ponderado
        java.util.List<Arista> ponderado = Arrays.asList(
                new Arista("A", "B", 5, false, true),
                new Arista("A", "C", 2, false, true),
                new Arista("B", "D", 3, false, true)
        );
        mostrarGrafo("Ponderado", vertices, ponderado);

        // Ejemplo 4: No Ponderado
        java.util.List<Arista> noPonderado = Arrays.asList(
                new Arista("A", "B", 0, false, false),
                new Arista("B", "C", 0, false, false),
                new Arista("C", "A", 0, false, false)
        );
        mostrarGrafo("No Ponderado", vertices, noPonderado);
    }
}
