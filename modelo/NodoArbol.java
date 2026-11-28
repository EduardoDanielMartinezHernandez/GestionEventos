package modelo;

// Nodo del árbol binario de búsqueda
public class NodoArbol {

    private Evento dato;
    private NodoArbol izquierdo;
    private NodoArbol derecho;

    public NodoArbol(Evento dato) {
        this.dato = dato;
    }

    public Evento getDato() {
        return dato;
    }

    public NodoArbol getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoArbol izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoArbol getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoArbol derecho) {
        this.derecho = derecho;
    }
}
