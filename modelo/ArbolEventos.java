package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Árbol binario de búsqueda de eventos, ordenado por nombre o por fecha
public class ArbolEventos {

    private NodoArbol raiz;
    private boolean porNombre;

    public ArbolEventos(boolean porNombre) {
        this.porNombre = porNombre;
    }

    // Compara dos eventos según el criterio del árbol
    private int comparar(Evento a, Evento b) {
        if (porNombre) {
            return a.getNombre().compareToIgnoreCase(b.getNombre());
        }
        return a.getFecha().compareTo(b.getFecha());
    }

    public void insertar(Evento evento) {
        raiz = insertar(raiz, evento);
    }

    private NodoArbol insertar(NodoArbol nodo, Evento evento) {
        if (nodo == null) {
            return new NodoArbol(evento);
        }
        // Los valores iguales se van a la derecha
        if (comparar(evento, nodo.getDato()) < 0) {
            nodo.setIzquierdo(insertar(nodo.getIzquierdo(), evento));
        } else {
            nodo.setDerecho(insertar(nodo.getDerecho(), evento));
        }
        return nodo;
    }

    // Solo se usa en el árbol ordenado por nombre
    public Evento buscarPorNombre(String nombre) {
        NodoArbol actual = raiz;
        while (actual != null) {
            int resultado = nombre.compareToIgnoreCase(actual.getDato().getNombre());
            if (resultado == 0) {
                return actual.getDato();
            }
            actual = (resultado < 0) ? actual.getIzquierdo() : actual.getDerecho();
        }
        return null;
    }

    // Solo se usa en el árbol ordenado por fecha
    public Evento buscarPorFecha(LocalDate fecha) {
        NodoArbol actual = raiz;
        while (actual != null) {
            int resultado = fecha.compareTo(actual.getDato().getFecha());
            if (resultado == 0) {
                return actual.getDato();
            }
            actual = (resultado < 0) ? actual.getIzquierdo() : actual.getDerecho();
        }
        return null;
    }

    // Izquierdo, raíz, derecho: devuelve los eventos ya ordenados
    public List<Evento> inorden() {
        List<Evento> lista = new ArrayList<>();
        inorden(raiz, lista);
        return lista;
    }

    private void inorden(NodoArbol nodo, List<Evento> lista) {
        if (nodo != null) {
            inorden(nodo.getIzquierdo(), lista);
            lista.add(nodo.getDato());
            inorden(nodo.getDerecho(), lista);
        }
    }

    // Raíz, izquierdo, derecho
    public List<Evento> preorden() {
        List<Evento> lista = new ArrayList<>();
        preorden(raiz, lista);
        return lista;
    }

    private void preorden(NodoArbol nodo, List<Evento> lista) {
        if (nodo != null) {
            lista.add(nodo.getDato());
            preorden(nodo.getIzquierdo(), lista);
            preorden(nodo.getDerecho(), lista);
        }
    }

    // Izquierdo, derecho, raíz
    public List<Evento> postorden() {
        List<Evento> lista = new ArrayList<>();
        postorden(raiz, lista);
        return lista;
    }

    private void postorden(NodoArbol nodo, List<Evento> lista) {
        if (nodo != null) {
            postorden(nodo.getIzquierdo(), lista);
            postorden(nodo.getDerecho(), lista);
            lista.add(nodo.getDato());
        }
    }
}
