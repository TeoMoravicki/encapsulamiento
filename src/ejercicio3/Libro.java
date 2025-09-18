package ejercicio3;

import java.time.LocalDate;

public class Libro {
    private String titulo;
    private EstadoLibro estado;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private String usuarioReserva;
    private String usuarioPrestamo;

    public Libro(String titulo) {
        this.titulo = titulo;
        this.estado = EstadoLibro.DISPONIBLE;
    }

    // Getters y setters
    public String getTitulo() {
        return titulo;
    }

    public EstadoLibro getEstado() {
        return estado;
    }

    public void setEstado(EstadoLibro estado) {
        this.estado = estado;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public String getUsuarioReserva() {
        return usuarioReserva;
    }

    public void setUsuarioReserva(String usuarioReserva) {
        this.usuarioReserva = usuarioReserva;
    }

    public String getUsuarioPrestamo() {
        return usuarioPrestamo;
    }

    public void setUsuarioPrestamo(String usuarioPrestamo) {
        this.usuarioPrestamo = usuarioPrestamo;
    }

    @Override
    public String toString() {
        return "Libro: " + titulo +
                " - Estado: " + estado +
                (fechaDevolucion != null ? " - Fecha de devolución: " + fechaDevolucion : "");
    }
}