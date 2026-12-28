package practica12;

import java.awt.Color;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class PlanoCartesiano extends JPanel {

    boolean opcFigura = false;
    int indiceMalla = 0;

    private static final Color[] COLORES = {
        new Color(255, 59, 48), // Red
        new Color(255, 149, 0), // Orange
        new Color(255, 204, 0), // Yellow
        new Color(52, 199, 89), // Green
        new Color(0, 122, 255), // Blue
        new Color(88, 86, 214), // Indigo
        new Color(175, 82, 222) // Violet
    };

    private final Malla[] figuras = { // Vector de figuras a graficar
        Figuras3D.piramide(100, 100, 3, false), // Figura 1: Tetaedro
        Figuras3D.cubo(100), // Figura 2: Cubo
        Figuras3D.piramide(100, 100, 3, true), // Figura 3: Octaedro
        Figuras3D.prisma(100, 200, 4), // Figura 5: Prisma base cuadrada
        Figuras3D.prisma(100, 200, 3), // Figura 4: Prisma base triangular
        Figuras3D.piramide(50, 200, 4, false), // Figura 6: Piramide base cuadrada
        Figuras3D.piramide(50, 200, 5, false), // Figura 7: Piramide base Pentagonal
        Figuras3D.piramide(50, 200, 20, false), // Figura 8: Cono
        Figuras3D.prisma(100, 200, 20), // Figura 9: Cilindro
        Figuras3D.esfera(100, 20)
    };

    public PlanoCartesiano() {
        setBackground(Color.WHITE);
        /**
         * new Timer(1000, e -> { if (index < figuras.length) { index++;
         * repaint(); } else { ((Timer) e.getSource()).stop(); } }).start();
         */
    }

    /**
     * Dibujar componentes
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(getWidth() / 2, getHeight() / 2); // Se trasladan (Solo graficamente) todos los poligonos calculados
        g2.scale(1, -1); // Escalacion para respetar la posicion (x, +-y)

        //cuadricular(getWidth() / 2, getHeight() / 2, g);
        List<List<Point>> proyecciones = convertir3D2D(); // Proyeccion de mallas 3D a 2D
        /**
         * List<List<Point>> proyecciones = new ArrayList<>(); for (int i = 0; i
         * < figuras.length; i++) { proyecciones.add(new ArrayList<>()); } int
         * indiceMalla = 0; // Indice controlador de lista de mallas for (Malla
         * m : figuras) { for (Vertice v : m.getVertices()) {
         * proyecciones.get(indiceMalla).add(proyectar(v, 0, 0)); }
         * indiceMalla++; }
         */

        if (opcFigura) { // Graficar todas las figuras
            for (Malla m : figuras) {
                g2.setColor(COLORES[indiceMalla % COLORES.length]);
                for (Cara c : m.getCaras()) {
                    int n = c.indices.length;
                    int[] xs = new int[n];
                    int[] ys = new int[n];
                    for (int i = 0; i < n; i++) {
                        int indiceCara = c.indices[i];
                        Point p = proyecciones.get(indiceMalla).get(indiceCara);
                        xs[i] = p.x;
                        ys[i] = p.y;
                    }
                    g2.drawPolygon(xs, ys, n);
                }
                indiceMalla++;
            }
        } else {
            indiceMalla = indiceMalla % figuras.length; // Cicla el indice
            g2.setColor(COLORES[indiceMalla % COLORES.length]);
            for (Cara c : figuras[indiceMalla].getCaras()) {
                int n = c.indices.length;
                int[] xs = new int[n];
                int[] ys = new int[n];
                for (int i = 0; i < n; i++) {
                    int indiceCara = c.indices[i];
                    Point p = proyecciones.get(indiceMalla).get(indiceCara);
                    xs[i] = p.x;
                    ys[i] = p.y;
                }
                g2.drawPolygon(xs, ys, n);
            }
        }

        g2.dispose();
    }

    /**
     * Cuadriculado del frame
     */
    private void cuadricular(int centroX, int centroY, Graphics g) {
        g.setColor(new Color(222, 222, 222));
        for (int i = centroX; i < getWidth(); i += 20) { // +
            g.drawLine(i, 0, i, getHeight());
        }
        for (int i = centroX; i > 0; i -= 20) { // -
            g.drawLine(i, 0, i, getHeight());
        }
        for (int i = centroY; i < getHeight(); i += 20) { // +
            g.drawLine(0, i, getWidth(), i);
        }
        for (int i = centroY; i > 0; i -= 20) { // -
            g.drawLine(0, i, getWidth(), i);
        }
        g.setColor(Color.BLACK);
        g.drawLine(0, centroY, getWidth(), centroY);
        g.drawLine(centroX, 0, centroX, getHeight());
    }

    /**
     * Proyeccion de los objetos tipo Malla a objetos Vertices 2D
     */
    private Point proyectar(Vertice v, int posX, int posY) {
        double distancia = 500;
        double factor = distancia / (distancia + v.z);

        int x = (int) (v.x * factor + posX / 2);
        int y = (int) (v.y * factor + posY / 2);

        return new Point(x, y);
    }

    private List<List<Point>> convertir3D2D() {
        List<List<Point>> proyecciones = new ArrayList<>();
        for (int i = 0; i < figuras.length; i++) {
            proyecciones.add(new ArrayList<>());
        }
        int indiceMalla = 0; // Indice controlador de lista de mallas
        for (Malla m : figuras) {
            for (Vertice v : m.getVertices()) {
                proyecciones.get(indiceMalla).add(proyectar(v, 0, 0));
            }
            indiceMalla++;
        }
        return proyecciones;
    }

    public Vertice rotarX(Vertice v, double angulo) {
        double cos = Math.cos(angulo);
        double sin = Math.sin(angulo);

        double y = v.y * cos - v.z * sin;
        double z = v.y * sin + v.z * cos;

        return new Vertice(v.x, y, z);
    }

}
