package modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;

public class Evento {

    public static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String clave;
    private String nombre;
    private LocalDate fecha;
    private String responsable;
    private String lugar;
    // Conjunto de participantes: no permite nombres repetidos
    private Set<String> participantes;

    public Evento(String clave, String nombre, LocalDate fecha, String responsable, String lugar) {
        this.clave = clave;
        this.nombre = nombre;
        this.fecha = fecha;
        this.responsable = responsable;
        this.lugar = lugar;
        this.participantes = new HashSet<>();
    }

    public String getClave() {
        return clave;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public Set<String> getParticipantes() {
        return participantes;
    }

    // Devuelve false si el participante ya estaba inscrito
    public boolean agregarParticipante(String nombre) {
        return participantes.add(nombre);
    }

    public boolean tieneParticipante(String nombre) {
        return participantes.contains(nombre);
    }

    @Override
    public String toString() {
        return "[" + clave + "] " + nombre + " | " + fecha.format(FORMATO)
                + " | Responsable: " + responsable + " | Lugar: " + lugar
                + " | Participantes: " + participantes.size();
    }
}
