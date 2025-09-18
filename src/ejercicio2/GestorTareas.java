package ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class GestorTareas {
    private List<Tarea> tareas;
    private int contadorId;

    public GestorTareas() {
        this.tareas = new ArrayList<>();
        this.contadorId = 1;
    }

    // Crear una nueva tarea
    public int crearTarea(String titulo, String descripcion) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return -1; // Indicador de error por título vacío
        }

        Tarea nuevaTarea = new Tarea(contadorId++, titulo, descripcion, false);
        tareas.add(nuevaTarea);
        return nuevaTarea.getId();
    }

    // Marcar una tarea como completada
    public boolean marcarComoHecha(int id) {
        for (Tarea tarea : tareas) {
            if (tarea.getId() == id) {
                if (tarea.isEstado()) {
                    return false; // Ya estaba marcada como hecha
                }
                tarea.setEstado(true);
                return true;
            }
        }
        return false; // No se encontró la tarea
    }

    // Eliminar una tarea
    public boolean eliminarTarea(int id) {
        for (int i = 0; i < tareas.size(); i++) {
            if (tareas.get(i).getId() == id) {
                tareas.remove(i);
                return true;
            }
        }
        return false; // No se encontró la tarea
    }

    // Obtener todas las tareas (devolvemos copias para mantener la privacidad)
    public List<Tarea> obtenerTodasLasTareas() {
        List<Tarea> copiaTareas = new ArrayList<>();
        for (Tarea tarea : tareas) {
            copiaTareas.add(new Tarea(tarea.getId(), tarea.getTitulo(),
                    tarea.getDescripcion(), tarea.isEstado()));
        }
        return copiaTareas;
    }

    // Obtener una tarea específica por ID
    public Tarea obtenerTareaPorId(int id) {
        for (Tarea tarea : tareas) {
            if (tarea.getId() == id) {
                return new Tarea(tarea.getId(), tarea.getTitulo(),
                        tarea.getDescripcion(), tarea.isEstado());
            }
        }
        return null;
    }
}