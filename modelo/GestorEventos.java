package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GestorEventos {

    // Sección 1: diccionario, la clave del evento apunta al evento
    private Map<String, Evento> eventos = new HashMap<>();

    // Sección 3: dos árboles, uno ordenado por nombre y otro por fecha
    private ArbolEventos arbolNombre = new ArbolEventos(true);
    private ArbolEventos arbolFecha = new ArbolEventos(false);

    // Sección 1

    public boolean registrarEvento(Evento evento) {
        if (eventos.containsKey(evento.getClave())) {
            return false;
        }
        eventos.put(evento.getClave(), evento);
        arbolNombre.insertar(evento);
        arbolFecha.insertar(evento);
        return true;
    }

    public Evento consultarEvento(String clave) {
        return eventos.get(clave);
    }

    public boolean actualizarEvento(String clave, String nombre, LocalDate fecha,
                                    String responsable, String lugar) {
        Evento evento = eventos.get(clave);
        if (evento == null) {
            return false;
        }
        evento.setNombre(nombre);
        evento.setFecha(fecha);
        evento.setResponsable(responsable);
        evento.setLugar(lugar);
        // Cambió el nombre o la fecha, entonces se acomodan de nuevo los árboles
        reconstruirArboles();
        return true;
    }

    public boolean eliminarEvento(String clave) {
        Evento evento = eventos.remove(clave);
        if (evento == null) {
            return false;
        }
        reconstruirArboles();
        return true;
    }

    public List<Evento> listarEventos() {
        return new ArrayList<>(eventos.values());
    }

    private void reconstruirArboles() {
        arbolNombre = new ArbolEventos(true);
        arbolFecha = new ArbolEventos(false);
        for (Evento evento : eventos.values()) {
            arbolNombre.insertar(evento);
            arbolFecha.insertar(evento);
        }
    }

    // Sección 2

    public boolean registrarParticipante(String clave, String participante) {
        Evento evento = eventos.get(clave);
        if (evento == null) {
            return false;
        }
        return evento.agregarParticipante(participante);
    }

    public boolean estaInscrito(String clave, String participante) {
        Evento evento = eventos.get(clave);
        return evento != null && evento.tieneParticipante(participante);
    }

    public Set<String> listarParticipantes(String clave) {
        Evento evento = eventos.get(clave);
        if (evento == null) {
            return null;
        }
        return evento.getParticipantes();
    }

    // Sección 3

    public List<Evento> eventosPorNombre() {
        return arbolNombre.inorden();
    }

    public List<Evento> eventosPorFecha() {
        return arbolFecha.inorden();
    }

    public Evento buscarPorNombre(String nombre) {
        return arbolNombre.buscarPorNombre(nombre);
    }

    public Evento buscarPorFecha(LocalDate fecha) {
        return arbolFecha.buscarPorFecha(fecha);
    }

    public List<Evento> recorridoPreorden() {
        return arbolNombre.preorden();
    }

    public List<Evento> recorridoPostorden() {
        return arbolNombre.postorden();
    }
}
