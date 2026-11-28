package vista;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Collection;
import java.util.Scanner;

import modelo.Evento;

public class VistaConsola {

    private Scanner teclado = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println();
        System.out.println("GESTION DE EVENTOS ACADEMICOS");
        System.out.println("1. Registrar evento");
        System.out.println("2. Consultar evento por clave");
        System.out.println("3. Actualizar evento");
        System.out.println("4. Eliminar evento");
        System.out.println("5. Mostrar todos los eventos");
        System.out.println("6. Registrar participante");
        System.out.println("7. Consultar si un participante esta inscrito");
        System.out.println("8. Mostrar participantes de un evento");
        System.out.println("9. Mostrar eventos ordenados por nombre");
        System.out.println("10. Mostrar eventos ordenados por fecha");
        System.out.println("11. Buscar evento por nombre");
        System.out.println("12. Buscar evento por fecha");
        System.out.println("13. Recorrer el arbol (preorden y postorden)");
        System.out.println("0. Salir");
    }

    public int leerOpcion() {
        System.out.print("Opcion: ");
        try {
            return Integer.parseInt(teclado.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String leerTexto(String mensaje) {
        System.out.print(mensaje + ": ");
        return teclado.nextLine().trim();
    }

    // Pide la fecha hasta que se escriba en el formato correcto
    public LocalDate leerFecha(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje + " (dd/MM/yyyy)");
            try {
                return LocalDate.parse(texto, Evento.FORMATO);
            } catch (DateTimeParseException e) {
                System.out.println("Fecha no valida, intenta de nuevo.");
            }
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarEvento(Evento evento) {
        System.out.println(evento);
    }

    public void mostrarEventos(Collection<Evento> eventos) {
        if (eventos.isEmpty()) {
            System.out.println("No hay eventos registrados.");
            return;
        }
        for (Evento evento : eventos) {
            System.out.println(evento);
        }
    }

    public void mostrarParticipantes(Collection<String> participantes) {
        if (participantes.isEmpty()) {
            System.out.println("Este evento aun no tiene participantes.");
            return;
        }
        for (String nombre : participantes) {
            System.out.println("- " + nombre);
        }
    }
}
