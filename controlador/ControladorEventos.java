package controlador;

import java.time.LocalDate;
import java.util.Set;

import modelo.Evento;
import modelo.GestorEventos;
import vista.VistaConsola;

public class ControladorEventos {

    private GestorEventos gestor = new GestorEventos();
    private VistaConsola vista = new VistaConsola();

    public void iniciar() {
        int opcion;
        do {
            vista.mostrarMenu();
            opcion = vista.leerOpcion();
            ejecutar(opcion);
        } while (opcion != 0);
    }

    private void ejecutar(int opcion) {
        switch (opcion) {
            case 1:
                registrarEvento();
                break;
            case 2:
                consultarEvento();
                break;
            case 3:
                actualizarEvento();
                break;
            case 4:
                eliminarEvento();
                break;
            case 5:
                vista.mostrarEventos(gestor.listarEventos());
                break;
            case 6:
                registrarParticipante();
                break;
            case 7:
                consultarParticipante();
                break;
            case 8:
                mostrarParticipantes();
                break;
            case 9:
                vista.mostrarEventos(gestor.eventosPorNombre());
                break;
            case 10:
                vista.mostrarEventos(gestor.eventosPorFecha());
                break;
            case 11:
                buscarPorNombre();
                break;
            case 12:
                buscarPorFecha();
                break;
            case 13:
                recorrerArbol();
                break;
            case 0:
                vista.mostrarMensaje("Hasta luego.");
                break;
            default:
                vista.mostrarMensaje("Opcion no valida.");
        }
    }

    private void registrarEvento() {
        String clave = vista.leerTexto("Clave del evento");
        String nombre = vista.leerTexto("Nombre del evento");
        LocalDate fecha = vista.leerFecha("Fecha");
        String responsable = vista.leerTexto("Responsable");
        String lugar = vista.leerTexto("Lugar");

        Evento evento = new Evento(clave, nombre, fecha, responsable, lugar);
        if (gestor.registrarEvento(evento)) {
            vista.mostrarMensaje("Evento registrado.");
        } else {
            vista.mostrarMensaje("Ya existe un evento con esa clave.");
        }
    }

    private void consultarEvento() {
        String clave = vista.leerTexto("Clave del evento");
        Evento evento = gestor.consultarEvento(clave);
        if (evento == null) {
            vista.mostrarMensaje("No se encontro el evento.");
        } else {
            vista.mostrarEvento(evento);
        }
    }

    private void actualizarEvento() {
        String clave = vista.leerTexto("Clave del evento a actualizar");
        if (gestor.consultarEvento(clave) == null) {
            vista.mostrarMensaje("No se encontro el evento.");
            return;
        }
        String nombre = vista.leerTexto("Nuevo nombre");
        LocalDate fecha = vista.leerFecha("Nueva fecha");
        String responsable = vista.leerTexto("Nuevo responsable");
        String lugar = vista.leerTexto("Nuevo lugar");

        gestor.actualizarEvento(clave, nombre, fecha, responsable, lugar);
        vista.mostrarMensaje("Evento actualizado.");
    }

    private void eliminarEvento() {
        String clave = vista.leerTexto("Clave del evento a eliminar");
        if (gestor.eliminarEvento(clave)) {
            vista.mostrarMensaje("Evento eliminado.");
        } else {
            vista.mostrarMensaje("No se encontro el evento.");
        }
    }

    private void registrarParticipante() {
        String clave = vista.leerTexto("Clave del evento");
        if (gestor.consultarEvento(clave) == null) {
            vista.mostrarMensaje("No se encontro el evento.");
            return;
        }
        String participante = vista.leerTexto("Nombre del participante");
        if (gestor.registrarParticipante(clave, participante)) {
            vista.mostrarMensaje("Participante registrado.");
        } else {
            vista.mostrarMensaje("Ese participante ya esta inscrito.");
        }
    }

    private void consultarParticipante() {
        String clave = vista.leerTexto("Clave del evento");
        if (gestor.consultarEvento(clave) == null) {
            vista.mostrarMensaje("No se encontro el evento.");
            return;
        }
        String participante = vista.leerTexto("Nombre del participante");
        if (gestor.estaInscrito(clave, participante)) {
            vista.mostrarMensaje("Si esta inscrito.");
        } else {
            vista.mostrarMensaje("No esta inscrito.");
        }
    }

    private void mostrarParticipantes() {
        String clave = vista.leerTexto("Clave del evento");
        Set<String> participantes = gestor.listarParticipantes(clave);
        if (participantes == null) {
            vista.mostrarMensaje("No se encontro el evento.");
        } else {
            vista.mostrarParticipantes(participantes);
        }
    }

    private void buscarPorNombre() {
        String nombre = vista.leerTexto("Nombre del evento");
        Evento evento = gestor.buscarPorNombre(nombre);
        if (evento == null) {
            vista.mostrarMensaje("No se encontro el evento.");
        } else {
            vista.mostrarEvento(evento);
        }
    }

    private void buscarPorFecha() {
        LocalDate fecha = vista.leerFecha("Fecha a buscar");
        Evento evento = gestor.buscarPorFecha(fecha);
        if (evento == null) {
            vista.mostrarMensaje("No hay eventos en esa fecha.");
        } else {
            vista.mostrarEvento(evento);
        }
    }

    private void recorrerArbol() {
        vista.mostrarMensaje("Preorden:");
        vista.mostrarEventos(gestor.recorridoPreorden());
        vista.mostrarMensaje("Postorden:");
        vista.mostrarEventos(gestor.recorridoPostorden());
    }
}
