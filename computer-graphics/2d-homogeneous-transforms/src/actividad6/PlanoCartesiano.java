package actividad6;

import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Graphics;
import java.awt.Polygon;

class PlanoCartesiano extends JPanel {

    int index = 0;
    double[][][] figuras;
    private static final Color[] COLORES = {
        new Color(255, 59, 48), // Red
        new Color(255, 149, 0), // Orange
        new Color(255, 204, 0), // Yellow
        new Color(52, 199, 89), // Green
        new Color(0, 122, 255), // Blue
        new Color(88, 86, 214), // Indigo
        new Color(175, 82, 222) // Violet
    };

    public PlanoCartesiano(int opc) {
        setBackground(Color.WHITE);

        // Generación de figuras
        switch (opc) {
            case 2 -> {
                P2();
            }
            case 4 -> {
                P4();
            }
            case 5 -> {
                P5();
            }
            case 6 -> {
                P6();
            }
        }

        new Timer(1000, e -> {
            if (index < figuras.length) {
                index++;
                repaint();
            } else {
                ((Timer) e.getSource()).stop();
            }
        }).start();
    }

    /**
     * Dibujar componentes
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        int centroX = getWidth() / 2;
        int centroY = getHeight() / 2;

        cuadricular(centroX, centroY, graphics);

        TrasladarPlano tP = new TrasladarPlano(centroX, centroY); // Se crea el objeto auxiliar de traslación del plano

        for (int i = 0; i < index; i++) {
            Polygon p = convertirPoligono(figuras[i]);
            Polygon poligono = tP.trasladarPoligono(p);
            graphics.setColor(COLORES[i % COLORES.length]);
            if (i == 0) {
                graphics.setColor(Color.BLACK);
            }
            graphics.drawPolygon(poligono);
        }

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
     * Convierte un arreglo double[][] a un objeto Polygon
     */
    private static Polygon convertirPoligono(double[][] puntos) {
        int n = puntos[0].length;

        int[] xPoints = new int[n];
        int[] yPoints = new int[n];

        for (int i = 0; i < n; i++) {
            xPoints[i] = (int) Math.round(puntos[0][i]);
            yPoints[i] = (int) Math.round(puntos[1][i]);
        }

        return new Polygon(xPoints, yPoints, n);
    }

    /**
     * Método de calculo de figuras en el inciso 2)
     */
    private void P2() {
        TransformacionHomogenea t = new TransformacionHomogenea();

        double[][] cuadrado = {
            {0, 100, 100, 0},
            {0, 0, 100, 100}
        };

        double[][] c1 = t.multiplicacion(t.T(50, 50), t.matrizPuntos(cuadrado));
        double[][] c2 = t.multiplicacion(t.R(45), t.matrizPuntos(c1));
        double[][] c3 = t.multiplicacion(t.R(50, 50, 30), t.matrizPuntos(c2));
        double[][] c4 = t.multiplicacion(t.S(2, 2), t.matrizPuntos(c3));
        double[][] c5 = t.multiplicacion(t.TInv(50, 50), t.matrizPuntos(c4));
        double[][] c6 = t.multiplicacion(t.S(100, 100, .5, .5), t.matrizPuntos(c5));
        double[][] c7 = t.multiplicacion(t.SInv(.7, .7), t.matrizPuntos(c6));

        figuras = new double[][][]{cuadrado, c1, c2, c3, c4, c5, c6, c7};
    }

    /**
     * Método de calculo de figuras en el inciso 2)
     */
    private void P4() {
        TransformacionHomogenea t = new TransformacionHomogenea();

        double[][] cuadrado = {
            {0, 100, 100, 0},
            {0, 0, 100, 100}
        };

        double[][] c1 = t.multiplicacion(t.RefX(), t.matrizPuntos(cuadrado));
        double[][] c2 = t.multiplicacion(t.RefY(), t.matrizPuntos(c1));
        double[][] c3 = t.multiplicacion(t.RefOrigen(), t.matrizPuntos(c2));
        double[][] c4 = t.multiplicacion(t.RefYigualX(), t.matrizPuntos(c3));
        double[][] c5 = t.multiplicacion(t.RefYigualMenosX(), t.matrizPuntos(c4));
        double[][] c6 = t.multiplicacion(t.CX(1), t.matrizPuntos(c5));
        double[][] c7 = t.multiplicacion(t.CXLinea(50, 1), t.matrizPuntos(c6));
        double[][] c8 = t.multiplicacion(t.CY(1), t.matrizPuntos(c7));
        double[][] c9 = t.multiplicacion(t.CYLinea(50, 1), t.matrizPuntos(c8));

        figuras = new double[][][]{cuadrado, c1, c2, c3, c4, c5, c6, c7, c8, c9};
    }

    /**
     * Método de calculo de figuras en el inciso 2)
     */
    private void P5() {
        TransformacionHomogenea t = new TransformacionHomogenea();

        double[][] estrella = {
            {0, 30, 95, 40, 60, 0, -60, -40, -95, -30},
            {100, 40, 35, -10, -80, -35, -80, -10, 35, 40}
        };

        double[][] c1 = t.multiplicacion(t.T(-80, 120), t.matrizPuntos(estrella));
        double[][] c2 = t.multiplicacion(t.S(1.5, 0.8), t.matrizPuntos(c1));
        double[][] c3 = t.multiplicacion(t.R(30), t.matrizPuntos(c2));
        double[][] c4 = t.multiplicacion(t.RefY(), t.matrizPuntos(c3));
        double[][] c5 = t.multiplicacion(t.CX(-2), t.matrizPuntos(c4));
        double[][] c6 = t.multiplicacion(t.R(200, 50, -25), t.matrizPuntos(c5));

        figuras = new double[][][]{estrella, c1, c2, c3, c4, c5, c6};
    }

    /**
     * Método de calculo de figuras en el inciso 2)
     */
    private void P6() {
        TransformacionHomogenea t = new TransformacionHomogenea();

        double[][] estrella = {
            {0, 30, 95, 40, 60, 0, -60, -40, -95, -30},
            {100, 40, 35, -10, -80, -35, -80, -10, 35, 40}
        };

        double[][] matrizCompuesta = t.multiplicacion(t.R(200, 50, -25),
                t.multiplicacion(t.CX(-2),
                        t.multiplicacion(t.RefY(),
                                t.multiplicacion(t.R(30),
                                        t.multiplicacion(t.S(1.5, 0.8),
                                                t.T(-80, 120))))));

        double[][] resultado = t.multiplicacion(matrizCompuesta, t.matrizPuntos(estrella));

        figuras = new double[][][]{estrella, resultado};
    }

    /**
     * Clase auxiliar para realizar graficación tomando el centro del JPanel
     * como coordenadas: (0,0)
     */
    private static class TrasladarPlano {

        int centroX;
        int centroY;

        public TrasladarPlano(int centroX, int centroY) {
            this.centroX = centroX;
            this.centroY = centroY;
        }

        private Polygon trasladarPoligono(Polygon poligono) {
            int n = poligono.npoints;

            int[] xs = new int[n];
            int[] ys = new int[n];

            for (int i = 0; i < n; i++) {
                xs[i] = poligono.xpoints[i] + centroX;
                ys[i] = -poligono.ypoints[i] + centroY;
            }

            return new Polygon(xs, ys, n);
        }
    }
}
