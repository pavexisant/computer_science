
import java.awt.Color;
import javax.swing.JFrame;
import java.awt.Graphics;

public class FractalArbol extends JFrame {

    Graphics g;
    double r = 0.7;
    double angulo = 45;
    double delta = Math.toRadians(angulo);

    public FractalArbol() {
        setTitle("Dosel Fractal");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void paint(Graphics g) {
        super.paint(g);

        int centroX = Math.round(getWidth() / 2);
        int centroY = Math.round(getHeight() / 2);

        // Cuadriculado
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

        DibujarFiguras dibujar = new DibujarFiguras(centroX, centroY, g);

        g.setColor(new Color(100, 170, 100));

        graficarArbol(dibujar, 0, 0, 100, Math.toRadians(90), 7);
    }

    public void graficarArbol(DibujarFiguras dibujar, double x1, double y1, double longitud, double theta, int n) {
        // Verificar/Negar longitudes infinitas
        if (longitud <= 0.5) return;
        // Calcular puntos de fin de rama
        double x2 = x1 + longitud * Math.cos(theta);
        double y2 = y1 + longitud * Math.sin(theta);
        // Dibujar rama
        dibujar.linea((int) Math.round(x1), (int) Math.round(y1), (int) Math.round(x2), (int) Math.round(y2));
        // Comprobar el número de iteración actual
        if (n <= 0) return;
        // Calcular la siguiente longitud tomando en cuenta el factor de proporción
        longitud *=  r;
        graficarArbol(dibujar, x2, y2, longitud, theta + delta, n - 1);
        graficarArbol(dibujar, x2, y2, longitud, theta - delta, n - 1);
    }

    public static void main(String[] args) {
        new FractalArbol();
    }

    public static class DibujarFiguras {

        int centroX;
        int centroY;
        Graphics g;

        public DibujarFiguras(int centroX, int centroY, Graphics g) {
            this.centroX = centroX;
            this.centroY = centroY;
            this.g = g;
        }

        private void linea(int x1, int y1, int x2, int y2) {
            y1 *= -1;
            y2 *= -1;
            g.drawLine(x1 + centroX, y1 + centroY, x2 + centroX, y2 + centroY);
        }
    }
}
