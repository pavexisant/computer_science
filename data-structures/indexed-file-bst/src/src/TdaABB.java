package src;

public class TdaABB {
    private Nodo raiz;

    public TdaABB() {
        raiz = null;
    }
    
    public void insertar(Indice informacion) {
        raiz = insertarRec(raiz, informacion);
    }

    private Nodo insertarRec(Nodo nodo, Indice informacion) {
        if (nodo == null) {
            return new Nodo(informacion);
        }

        if (informacion.getClave() < nodo.informacion.getClave()) {
            nodo.izq = insertarRec(nodo.izq, informacion);
        } else {
            if (informacion.getClave() > nodo.informacion.getClave()) {
                nodo.der = insertarRec(nodo.der, informacion);
            }
        }
        return nodo;
    }
    
    public Nodo buscarNodo(int clave) {
        return buscarNodoRec(raiz, clave);
    }

    private Nodo buscarNodoRec(Nodo nodo, int clave) {
        if (nodo == null) {
            return null;
        }
        
        if (clave == nodo.informacion.getClave()) {
            return nodo;
        }
        
        if (clave < nodo.informacion.getClave()) {
            return buscarNodoRec(nodo.izq, clave);
        } else {
            return buscarNodoRec(nodo.der, clave);
        }
    }
    
}
