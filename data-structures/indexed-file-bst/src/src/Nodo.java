package src;

public class Nodo {
    Indice informacion;
    Nodo izq;
    Nodo der;

    public Nodo(Indice informacion) {
        this.informacion = informacion;
        izq = der = null;
    }
        
}
