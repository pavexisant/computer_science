package practica12;

import java.util.ArrayList;
import java.util.List;

public class Malla {
    public List<Vertice> vertices = new ArrayList<>();
    public List<Cara> caras = new ArrayList<>();

    public Malla(List<Vertice> vertices, List<Cara> caras) {
        this.vertices = vertices;
        this.caras = caras;
    }

    public List<Vertice> getVertices() {
        return vertices;
    }

    public List<Cara> getCaras() {
        return caras;
    }
}
