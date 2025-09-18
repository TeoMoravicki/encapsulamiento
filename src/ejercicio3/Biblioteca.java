package ejercicio3;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Libro> libros;

    public Biblioteca() {
        this.libros = new ArrayList<>();
    }

    // Agregar un libro a la biblioteca
    public boolean agregarLibro(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return false;
        }

        // Verificar si el libro ya existe
        for (Libro libro : libros) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                return false;
            }
        }

        libros.add(new Libro(titulo));
        return true;
    }

    // Reservar un libro
    public boolean reservarLibro(String titulo, String usuario) {
        Libro libro = buscarLibro(titulo);
        if (libro == null || usuario == null || usuario.trim().isEmpty()) {
            return false;
        }

        if (libro.getEstado() == EstadoLibro.DISPONIBLE) {
            libro.setEstado(EstadoLibro.RESERVADO);
            libro.setUsuarioReserva(usuario);
            return true;
        }

        return false;
    }

    // Cancelar reserva de un libro
    public boolean cancelarReserva(String titulo, String usuario) {
        Libro libro = buscarLibro(titulo);
        if (libro == null || usuario == null || usuario.trim().isEmpty()) {
            return false;
        }

        if (libro.getEstado() == EstadoLibro.RESERVADO &&
                usuario.equals(libro.getUsuarioReserva())) {
            libro.setEstado(EstadoLibro.DISPONIBLE);
            libro.setUsuarioReserva(null);
            return true;
        }

        return false;
    }

    // Prestar un libro
    public boolean prestarLibro(String titulo, String usuario, int diasPrestamo) {
        if (diasPrestamo <= 0) {
            return false;
        }

        Libro libro = buscarLibro(titulo);
        if (libro == null || usuario == null || usuario.trim().isEmpty()) {
            return false;
        }

        // Solo se puede prestar si está disponible o reservado por el mismo usuario
        if (libro.getEstado() == EstadoLibro.DISPONIBLE ||
                (libro.getEstado() == EstadoLibro.RESERVADO && usuario.equals(libro.getUsuarioReserva()))) {

            libro.setEstado(EstadoLibro.PRESTADO);
            libro.setFechaPrestamo(LocalDate.now());
            libro.setFechaDevolucion(LocalDate.now().plusDays(diasPrestamo));
            libro.setUsuarioPrestamo(usuario);
            libro.setUsuarioReserva(null); // Limpiar reserva si existía
            return true;
        }

        return false;
    }

    // Devolver un libro y calcular multa si hay retraso
    public double devolverLibro(String titulo, String usuario) {
        Libro libro = buscarLibro(titulo);
        if (libro == null || usuario == null || usuario.trim().isEmpty()) {
            return -1; // Error
        }

        if (libro.getEstado() != EstadoLibro.PRESTADO || !usuario.equals(libro.getUsuarioPrestamo())) {
            return -1; // No se puede devolver un libro que no está prestado o no fue prestado a este usuario
        }

        // Calcular multa si hay retraso
        LocalDate hoy = LocalDate.now();
        long diasRetraso = ChronoUnit.DAYS.between(libro.getFechaDevolucion(), hoy);
        double multa = 0;

        if (diasRetraso > 0) {
            multa = diasRetraso * 2.0; // Multa de $2 por día de retraso
        }

        // Restablecer el libro
        libro.setEstado(EstadoLibro.DISPONIBLE);
        libro.setFechaPrestamo(null);
        libro.setFechaDevolucion(null);
        libro.setUsuarioPrestamo(null);

        return multa;
    }

    // Buscar un libro por título
    private Libro buscarLibro(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                return libro;
            }
        }
        return null;
    }

    // Obtener información de un libro
    public String obtenerInfoLibro(String titulo) {
        Libro libro = buscarLibro(titulo);
        if (libro == null) {
            return "Libro no encontrado.";
        }
        return libro.toString();
    }

    // Listar todos los libros
    public List<Libro> obtenerTodosLosLibros() {
        return new ArrayList<>(libros); // Devolver copia para mantener encapsulamiento
    }

    // Obtener libros por estado
    public List<Libro> obtenerLibrosPorEstado(EstadoLibro estado) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : libros) {
            if (libro.getEstado() == estado) {
                resultado.add(libro);
            }
        }
        return resultado;
    }
}