package src;

public class Vino {
    private int clave;
    private String nombre;
    private String productor;
    private float alcohol;
    private String pais;
    
    public Vino() { // Constructor vacío
        
    }
    
    public Vino(int clave, String nombre, String productor, float alcohol, String pais) {
        this.clave = clave;
        this.nombre = nombre;
        this.productor = productor;
        this.alcohol = alcohol;
        this.pais = pais;
    }

    public int getClave() {
        return clave;
    }

    public String getNombre() {
        return nombre;
    }

    public String getProductor() {
        return productor;
    }

    public float getAlcohol() {
        return alcohol;
    }

    public String getPais() {
        return pais;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setProductor(String productor) {
        this.productor = productor;
    }

    public void setAlcohol(float alcohol) {
        this.alcohol = alcohol;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
    
}
