package practica12;

import java.util.ArrayList;
import java.util.List;

public class Figuras3D {

    public static Malla tetraedro(double lado, boolean octa) {

        List<Vertice> vertices = new ArrayList<>();
        List<Cara> caras = new ArrayList<>();

        double alto = lado / Math.sqrt(2);
        double h = lado / 2;

        // Vertices
        vertices.add(new Vertice(0, alto, 0)); // Vertice punta superior 0 
        vertices.add(new Vertice(-h, 0, -h)); // 1
        vertices.add(new Vertice(h, 0, -h)); // 2
        vertices.add(new Vertice(0, 0, h)); // 3
        // Caras
        caras.add(new Cara(new int[]{1, 2, 3}));
        caras.add(new Cara(new int[]{0, 2, 3}));
        caras.add(new Cara(new int[]{0, 1, 2}));
        caras.add(new Cara(new int[]{0, 2, 3}));
        caras.add(new Cara(new int[]{0, 3, 1}));

        if (octa == true) {
            vertices.add(new Vertice(0, -alto, 0)); // Vertice punta inferior 4
            // Caras
            caras.add(new Cara(new int[]{4, 2, 3}));
            caras.add(new Cara(new int[]{4, 1, 2}));
            caras.add(new Cara(new int[]{4, 2, 3}));
            caras.add(new Cara(new int[]{4, 3, 1}));
        }

        return new Malla(vertices, caras);
    }

    public static Malla cubo(double h) {
        List<Vertice> vertices = new ArrayList<>();
        List<Cara> caras = new ArrayList<>();

        // Vertices
        vertices.add(new Vertice(-h, -h, -h)); // 1
        vertices.add(new Vertice(h, -h, -h)); // 2
        vertices.add(new Vertice(h, h, -h)); // 3
        vertices.add(new Vertice(-h, h, -h)); // 4
        vertices.add(new Vertice(-h, -h, h)); // 5
        vertices.add(new Vertice(h, -h, h)); // 6
        vertices.add(new Vertice(h, h, h)); // 7
        vertices.add(new Vertice(-h, h, h)); // 8

        // Caras
        caras.add(new Cara(new int[]{4, 5, 6, 7})); // Frente
        caras.add(new Cara(new int[]{0, 1, 2, 3})); // Trasera
        caras.add(new Cara(new int[]{1, 5, 6, 2})); // Derecha
        caras.add(new Cara(new int[]{0, 3, 7, 4})); // Izquierda
        caras.add(new Cara(new int[]{3, 2, 6, 7})); // Superior
        caras.add(new Cara(new int[]{0, 4, 5, 1})); // Inferior

        return new Malla(vertices, caras);
    }

    public static Malla piramide(double radio, double altura, int segmentos, boolean octa) {
        List<Vertice> vertices = new ArrayList<>();
        List<Cara> caras = new ArrayList<>();

        double base = -altura / 2; // Es la vertice de la base del cono

        vertices.add(new Vertice(0, altura, 0));// Vertice de la punta del cono
        int indicePunta = vertices.size() - 1; // Indice de la punta del cono

        // Crear vertices de la base circular
        for (int i = 0; i < segmentos; i++) {
            double angulo = (2 * Math.PI / segmentos) * i;
            double x = Math.cos(angulo) * radio;
            double z = Math.sin(angulo) * radio;
            vertices.add(new Vertice(x, base, z));
        }

        // Crear caras de los lados
        for (int i = 0; i < segmentos; i++) {
            int v1 = i + 1;
            int v2 = v1 % segmentos + 1;
            caras.add(new Cara(new int[]{indicePunta, v1, v2}));
        }

        // Crear la cara de la base
        vertices.add(new Vertice(0, base, 0));
        int indiceBase = vertices.size() - 1; // Es el indice del vertice de la base

        for (int i = 0; i < segmentos; i++) {
            int v1 = i + 1;
            int v2 = v1 % segmentos + 1;
            caras.add(new Cara(new int[]{indiceBase, v2, v1}));
        }

        if (octa == true) {
            vertices.add(new Vertice(0, -altura, 0)); // Vertice de la punta inferior
            int indicePuntaInf = vertices.size() - 1; // Indice de la punta inferior del cono
            // Crear caras de los lados
            for (int i = 0; i < segmentos; i++) {
                int v1 = i + 1;
                int v2 = v1 % segmentos + 1;
                caras.add(new Cara(new int[]{indicePuntaInf, v1, v2}));
            }
        }

        return new Malla(vertices, caras);
    }

    public static Malla prisma(double radio, double h, int segmentos) {
        List<Vertice> vertices = new ArrayList<>();
        List<Cara> caras = new ArrayList<>();

        // Vertices de la tapa superior
        for (int i = 0; i < segmentos; i++) {
            double angulo = (2 * Math.PI / segmentos) * i;
            double x = Math.cos(angulo) * radio;
            double z = Math.sin(angulo) * radio;
            vertices.add(new Vertice(x, h, z));
        }

        // Vertices de la tapa inferior
        for (int i = 0; i < segmentos; i++) {
            double angulo = (2 * Math.PI / segmentos) * i;
            double x = Math.cos(angulo) * radio;
            double z = Math.sin(angulo) * radio;
            vertices.add(new Vertice(x, -h, z));
        }

        // Caras laterales cuadradas
        for (int i = 0; i < segmentos; i++) {
            int v1Sup = i;
            int v2Sup = (i + 1) % segmentos;
            int v1Inf = segmentos + i;
            int v2Inf = segmentos + ((i + 1) % segmentos);

            caras.add(new Cara(new int[]{
                v1Sup, v2Sup, v2Inf, v1Inf
            }));
        }

        // Caras tapa superior
        int[] caraSuperior = new int[segmentos];
        for (int i = 0; i < segmentos; i++) {
            caraSuperior[i] = i;  // 0 hasta (segmentos / 2)
        }
        caras.add(new Cara(caraSuperior));

        // Caras tapa inferior
        int[] caraInferior = new int[segmentos];
        for (int i = 0; i < segmentos; i++) {
            caraInferior[i] = segmentos + (segmentos - 1 - i); // segmentos / 2 hasta segmentos
        }
        caras.add(new Cara(caraInferior));

        return new Malla(vertices, caras);
    }

    public static Malla esfera(double radio, int segmentos) {
        List<Vertice> vertices = new ArrayList<>();
        List<Cara> caras = new ArrayList<>();

        // Crear vertices
        for (int i = 0; i <= segmentos; i++) { // Calcula los anillos circulares en y
            double phi = Math.PI * i / segmentos;
            for (int j = 0; j <= segmentos; j++) { // Calcula las particiones en x
                double theta = 2 * Math.PI * j / segmentos;
                double x = radio * Math.sin(phi) * Math.cos(theta);
                double y = radio * Math.cos(phi);
                double z = radio * Math.sin(phi) * Math.sin(theta);
                vertices.add(new Vertice(x, y, z));
            }
        }

        for (int i = 0; i < segmentos; i++) { // Calcula los anillos circulares en y
            for (int j = 0; j < segmentos; j++) { // Calcula las particiones en x

                int v1 = i * (segmentos + 1) + j;
                int v2 = (i + 1) * (segmentos + 1) + j;
                int v3 = (i + 1) * (segmentos + 1) + (j + 1);
                int v4 = i * (segmentos + 1) + (j + 1);

                caras.add(new Cara(new int[]{
                    v1, v2, v3, v4
                }));
            }
        }

        return new Malla(vertices, caras);
    }
}
