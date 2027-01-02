package src;

public class Indice {
    private int clave;
    private long direccion;

    public Indice(int clave, long direccion) {
        this.clave = clave;
        this.direccion = direccion;
    }

    public int getClave() {
        return clave;
    }

    public long getDireccion() {
        return direccion;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public void setDireccion(long direccion) {
        this.direccion = direccion;
    }
    
}
