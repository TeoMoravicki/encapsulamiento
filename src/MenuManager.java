import java.util.Scanner;
import java.util.List;
import ejercicio1.Billetera;
import ejercicio2.GestorTareas;
import ejercicio2.Tarea;

public class MenuManager {
    private Scanner scanner;
    private Billetera billetera;
    private GestorTareas gestorTareas;

    public MenuManager(Billetera billetera, Scanner scanner) {
        this.billetera = billetera;
        this.scanner = scanner;
        this.gestorTareas = new GestorTareas();
    }

    public void mostrarMenuPrincipal() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n=== SISTEMA DE EJERCICIOS ===");
            System.out.println("1. Ejercicio 1 (Billetera)");
            System.out.println("2. Ejercicio 2 (Tareas)");
            System.out.println("3. Ejercicio 3");
            System.out.println("4. Ejercicio 4");
            System.out.println("5. Ejercicio 5");
            System.out.println("6. Ejercicio 6");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        gestionarBilletera();
                        break;
                    case 2:
                        gestionarTareas();
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        System.out.println("Opción en construcción.");
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente nuevamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
            }
        }
    }

    public void gestionarBilletera(){
        int op = -1;
        while (op != 0){
            System.out.println("\n--- GESTIÓN DE BILLETERA ---");
            System.out.println("1. Cargar saldo");
            System.out.println("2. Retirar saldo");
            System.out.println("3. Ver saldo");
            System.out.println("0. Volver");
            System.out.print("Ingrese una opción: ");

            try {
                op = Integer.parseInt(scanner.nextLine());
                switch (op){
                    case 1:
                        cargarSaldo();
                        break;
                    case 2:
                        retirarSaldo();
                        break;
                    case 3:
                        System.out.println("Saldo actual: " + billetera.getSaldo());
                        break;
                    case 0:
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch(NumberFormatException e){
                System.out.println("Ingrese una opción válida (número).");
            }
        }
    }

    private void retirarSaldo() {
        System.out.print("Ingrese el monto a retirar: ");
        try {
            double monto = Double.parseDouble(scanner.nextLine());
            boolean ok = billetera.retirarSaldo(monto);
            if(ok){
                System.out.println("Retiro realizado. Saldo restante: " + billetera.getSaldo());
            } else {
                System.out.println("No se pudo realizar el retiro. Saldo insuficiente.");
            }
        } catch(NumberFormatException e){
            System.out.println("Ingrese un número válido.");
        }
    }

    private void cargarSaldo() {
        System.out.print("Ingrese el monto a ingresar: ");
        try {
            double monto = Double.parseDouble(scanner.nextLine());
            billetera.cargarSaldo(monto);
            System.out.println("Saldo actualizado: " + billetera.getSaldo());
        } catch(NumberFormatException e){
            System.out.println("Ingrese un número válido");
        }
    }

    public void gestionarTareas() {
        int op = -1;
        while (op != 0){
            System.out.println("\n--- GESTIÓN DE TAREAS ---");
            System.out.println("1. Crear tarea");
            System.out.println("2. Marcar tarea como completada");
            System.out.println("3. Borrar tarea");
            System.out.println("4. Ver tareas");
            System.out.println("0. Volver");
            System.out.print("Ingrese una opción: ");

            try {
                op = Integer.parseInt(scanner.nextLine());
                switch (op){
                    case 1:
                        crearTarea();
                        break;
                    case 2:
                        marcarTareaCompletada();
                        break;
                    case 3:
                        borrarTarea();
                        break;
                    case 4:
                        verTareas();
                        break;
                    case 0:
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch(NumberFormatException e){
                System.out.println("Ingrese una opción válida (número).");
            }
        }
    }

    private void crearTarea(){
        System.out.println("Ingrese el título:");
        String titulo = scanner.nextLine();

        if (titulo.trim().isEmpty()) {
            System.out.println("Error: El título no puede estar vacío.");
            return;
        }

        System.out.println("Ingrese la descripción:");
        String descripcion = scanner.nextLine();

        int id = gestorTareas.crearTarea(titulo, descripcion);

        if (id != -1) {
            System.out.println("Tarea creada con éxito. ID: " + id);
        } else {
            System.out.println("Error al crear la tarea. El título no puede estar vacío.");
        }
    }

    private void marcarTareaCompletada() {
        System.out.println("Ingrese el ID de la tarea a marcar como completada:");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            boolean exito = gestorTareas.marcarComoHecha(id);

            if (exito) {
                System.out.println("Tarea marcada como completada.");
            } else {
                System.out.println("No se pudo marcar la tarea. Verifique el ID o si ya estaba completada.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Por favor, ingrese un ID válido (número).");
        }
    }

    private void borrarTarea() {
        System.out.println("Ingrese el ID de la tarea a eliminar:");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            boolean exito = gestorTareas.eliminarTarea(id);

            if (exito) {
                System.out.println("Tarea eliminada con éxito.");
            } else {
                System.out.println("No se pudo eliminar la tarea. Verifique el ID.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Por favor, ingrese un ID válido (número).");
        }
    }

    private void verTareas() {
        List<Tarea> tareas = gestorTareas.obtenerTodasLasTareas();

        if (tareas.isEmpty()) {
            System.out.println("No hay tareas para mostrar.");
        } else {
            System.out.println("\n--- LISTA DE TAREAS ---");
            for (Tarea tarea : tareas) {
                System.out.println(tarea);
            }
        }
    }
}