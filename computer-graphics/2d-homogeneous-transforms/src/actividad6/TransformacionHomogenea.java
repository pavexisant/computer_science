package actividad6;

public class TransformacionHomogenea {

    public double[][] multiplicacion(double[][] a, double[][] b) {
        int filasA = a.length;
        int columnasA = a[0].length;
        int filasB = b.length;
        int columnasB = b[0].length;

        // Verificar {A} m * n = {B} n * p
        if (columnasA != filasB) {
            throw new IllegalArgumentException("Multiplicación inválida: Columnas {A} ≠ Filas {B}");
        }

        double[][] matrizResultante = new double[filasA][columnasB];

        for (int i = 0; i < filasA; i++) {
            for (int j = 0; j < columnasB; j++) {
                for (int k = 0; k < columnasA; k++) { // k es el índice compartido
                    matrizResultante[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return matrizResultante;
    }

    /**
     * Método que regresa la matriz de traslación
     */
    public double[][] T(double dx, double dy) {
        return new double[][]{
            {1, 0, dx},
            {0, 1, dy},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de traslación inversa
     */
    public double[][] TInv(double dx, double dy) {
        return new double[][]{
            {1, 0, -dx},
            {0, 1, -dy},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de escalación basada en el origen de las
     * coordenadas
     */
    public double[][] S(double sx, double sy) {
        return new double[][]{
            {sx, 0, 0},
            {0, sy, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de escalación basada en un punto fijo
     */
    public double[][] S(double xP, double yP, double sx, double sy) {
        return new double[][]{
            {sx, 0, xP * (1 - sx)},
            {0, sy, yP * (1 - sy)},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de escalación inversa basada en el origen de
     * las coordenadas
     */
    public double[][] SInv(double sx, double sy) {
        return new double[][]{
            {1 / sx, 0, 0},
            {0, 1 / sy, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de rotación basada en el origen de las
     * coordenadas
     */
    public double[][] R(double theta) {
        double radianes = Math.toRadians(theta);
        double coseno = Math.cos(radianes);
        double seno = Math.sin(radianes);

        return new double[][]{
            {coseno, -seno, 0},
            {seno, coseno, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de rotación basada en un punto de rotación
     */
    public double[][] R(double xp, double yp, double theta) {
        double radianes = Math.toRadians(theta);
        double coseno = Math.cos(radianes);
        double seno = Math.sin(radianes);

        return new double[][]{
            {coseno, -seno, xp * (1 - coseno) + yp * seno},
            {seno, coseno, yp * (1 - coseno) - xp * seno},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de rotación inversa basada en el origen de
     * las coordenadas
     */
    public double[][] RInv(double theta) {
        double radianes = Math.toRadians(-theta);
        double coseno = Math.cos(radianes);
        double seno = Math.sin(radianes);

        return new double[][]{
            {coseno, -seno, 0},
            {seno, coseno, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que recibe los arreglos que contienen las coordenadas de los
     * puntos, y regresa la matriz de puntos homogénea
     */
    public double[][] matrizPuntos(double x[], double y[]) {
        double[][] matrizHomogenea = new double[x.length][3];

        for (int i = 0; i < x.length; i++) {
            matrizHomogenea[i][0] = x[i];
            matrizHomogenea[i][1] = y[i];
            matrizHomogenea[i][2] = 1;
        }

        return matrizHomogenea;
    }

    public double[][] matrizPuntos(double[][] original) {
        int n = original[0].length;
        double[][] matrizHomogenea = new double[3][n];

        for (int i = 0; i < n; i++) {
            matrizHomogenea[0][i] = original[0][i];
            matrizHomogenea[1][i] = original[1][i];
            matrizHomogenea[2][i] = 1;
        }

        return matrizHomogenea;
    }

    /**
     * Método que recibe la matriz de puntos homogénea y el renglón de las
     * coordenadas que se desea obtener (0 para x, 1 para y). Regresa un arreglo
     * con las coordenadas bien sea de x o de y según sea el caso, y el cual se
     * utilizará para dibujar el objeto gráfico.
     */
    public int[] actualizaPuntos(double[][] puntos, int coord) {
        int[] renglonCoordenadas = new int[puntos.length];
        for (int i = 0; i < puntos.length; i++) {
            renglonCoordenadas[i] = (int) puntos[i][coord];
        }
        return renglonCoordenadas;
    }

    /**
     * Método que regresa la matriz de reflexión de un objeto con respecto al
     * eje de las x
     */
    public double[][] RefX() {
        return new double[][]{
            {1, 0, 0},
            {0, -1, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de reflexión de un objeto con respecto al
     * eje de las y
     */
    public double[][] RefY() {
        return new double[][]{
            {-1, 0, 0},
            {0, 1, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de reflexión de un objeto con respecto de un
     * eje perpendicular al plano xy y que pasa a través del origen de las
     * coordenadas
     */
    public double[][] RefOrigen() {
        return new double[][]{
            {-1, 0, 0},
            {0, -1, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de reflexión de un objeto con respecto de la
     * línea y = x
     */
    public double[][] RefYigualX() {
        return new double[][]{
            {0, 1, 0},
            {1, 0, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de reflexión de un objeto con respecto de la
     * línea y = -x
     */
    public double[][] RefYigualMenosX() {
        return new double[][]{
            {0, -1, 0},
            {-1, 0, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de recorte (o inclinación) de la dirección
     * de x en relación con el eje de x
     */
    public double[][] CX(int SHx) {
        return new double[][]{
            {1, SHx, 0},
            {0, 1, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de recorte (o inclinación) de la dirección
     * de x en relación con otras líneas de referencia
     */
    public double[][] CXLinea(int Yref, int SHx) {
        return new double[][]{
            {1, SHx, -SHx * Yref},
            {0, 1, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de recorte (o inclinación) de la dirección
     * de x en relación con el eje de y
     */
    public double[][] CY(int SHy) {
        return new double[][]{
            {1, 0, 0},
            {SHy, 1, 0},
            {0, 0, 1}
        };
    }

    /**
     * Método que regresa la matriz de recorte (o inclinación) de la dirección
     * de y en relación con la línea x=xref
     */
    public double[][] CYLinea(int Xref, int SHy) {
        return new double[][]{
            {1, 0, 0},
            {SHy, 1, -SHy * Xref},
            {0, 0, 1}
        };
    }

}
