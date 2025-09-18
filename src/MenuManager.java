import java.util.Scanner;
import java.util.List;
import ejercicio1.Billetera;
import ejercicio2.GestorTareas;
import ejercicio2.Tarea;
import ejercicio3.Biblioteca;
import ejercicio3.EstadoLibro;
import ejercicio3.Libro;

public class MenuManager {
    private Scanner scanner;
    private Billetera billetera;
    private GestorTareas gestorTareas;
    private Biblioteca biblioteca;

    public MenuManager(Billetera billetera, Scanner scanner) {
        this.billetera = billetera;
        this.scanner = scanner;
        this.gestorTareas = new GestorTareas();
        this.biblioteca = new Biblioteca();
    }

    public void mostrarMenuPrincipal() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n=== SISTEMA DE EJERCICIOS ===");
            System.out.println("1. Ejercicio 1 (Billetera)");
            System.out.println("2. Ejercicio 2 (Tareas)");
            System.out.println("3. Ejercicio 3 (Biblioteca)");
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
                        gestionarBiblioteca();
                        break;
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
    public void gestionarBiblioteca() {
        int op = -1;
        while (op != 0) {
            System.out.println("\n--- GESTIÓN DE BIBLIOTECA ---");
            System.out.println("1. Agregar libro");
            System.out.println("2. Reservar libro");
            System.out.println("3. Cancelar reserva");
            System.out.println("4. Prestar libro");
            System.out.println("5. Devolver libro");
            System.out.println("6. Ver información de libro");
            System.out.println("7. Listar todos los libros");
            System.out.println("8. Listar libros disponibles");
            System.out.println("9. Listar libros prestados");
            System.out.println("10. Listar libros reservados");
            System.out.println("0. Volver");
            System.out.print("Ingrese una opción: ");

            try {
                op = Integer.parseInt(scanner.nextLine());
                switch (op) {
                    case 1:
                        agregarLibro();
                        break;
                    case 2:
                        reservarLibro();
                        break;
                    case 3:
                        cancelarReserva();
                        break;
                    case 4:
                        prestarLibro();
                        break;
                    case 5:
                        devolverLibro();
                        break;
                    case 6:
                        verInfoLibro();
                        break;
                    case 7:
                        listarTodosLosLibros();
                        break;
                    case 8:
                        listarLibrosDisponibles();
                        break;
                    case 9:
                        listarLibrosPrestados();
                        break;
                    case 10:
                        listarLibrosReservados();
                        break;
                    case 0:
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch(NumberFormatException e) {
                System.out.println("Ingrese una opción válida (número).");
            }
        }
    }

    private void agregarLibro() {
        System.out.println("Ingrese el título del libro:");
        String titulo = scanner.nextLine();

        boolean exito = biblioteca.agregarLibro(titulo);
        if (exito) {
            System.out.println("Libro agregado con éxito.");
        } else {
            System.out.println("Error al agregar el libro. Verifique que el título no esté vacío y que no exista ya.");
        }
    }

    private void reservarLibro() {
        System.out.println("Ingrese el título del libro:");
        String titulo = scanner.nextLine();

        System.out.println("Ingrese su nombre:");
        String usuario = scanner.nextLine();

        boolean exito = biblioteca.reservarLibro(titulo, usuario);
        if (exito) {
            System.out.println("Libro reservado con éxito.");
        } else {
            System.out.println("Error al reservar el libro. Verifique que el libro exista y esté disponible.");
        }
    }

    private void cancelarReserva() {
        System.out.println("Ingrese el título del libro:");
        String titulo = scanner.nextLine();

        System.out.println("Ingrese su nombre:");
        String usuario = scanner.nextLine();

        boolean exito = biblioteca.cancelarReserva(titulo, usuario);
        if (exito) {
            System.out.println("Reserva cancelada con éxito.");
        } else {
            System.out.println("Error al cancelar la reserva. Verifique que el libro exista y que usted sea quien lo reservó.");
        }
    }

    private void prestarLibro() {
        System.out.println("Ingrese el título del libro:");
        String titulo = scanner.nextLine();

        System.out.println("Ingrese su nombre:");
        String usuario = scanner.nextLine();

        System.out.println("Ingrese la cantidad de días del préstamo:");
        try {
            int dias = Integer.parseInt(scanner.nextLine());

            boolean exito = biblioteca.prestarLibro(titulo, usuario, dias);
            if (exito) {
                System.out.println("Libro prestado con éxito.");
            } else {
                System.out.println("Error al prestar el libro. Verifique que el libro exista, esté disponible o reservado a su nombre, y que los días sean válidos.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Por favor, ingrese un número válido para los días.");
        }
    }

    private void devolverLibro() {
        System.out.println("Ingrese el título del libro:");
        String titulo = scanner.nextLine();

        System.out.println("Ingrese su nombre:");
        String usuario = scanner.nextLine();

        double multa = biblioteca.devolverLibro(titulo, usuario);
        if (multa >= 0) {
            if (multa > 0) {
                System.out.println("Libro devuelto con éxito. Multa por retraso: $" + multa);
            } else {
                System.out.println("Libro devuelto con éxito. No hay multa.");
            }
        } else {
            System.out.println("Error al devolver el libro. Verifique que el libro exista y que usted sea quien lo tiene prestado.");
        }
    }

    private void verInfoLibro() {
        System.out.println("Ingrese el título del libro:");
        String titulo = scanner.nextLine();

        String info = biblioteca.obtenerInfoLibro(titulo);
        System.out.println(info);
    }

    private void listarTodosLosLibros() {
        List<Libro> libros = biblioteca.obtenerTodosLosLibros();
        if (libros.isEmpty()) {
            System.out.println("No hay libros en la biblioteca.");
        } else {
            System.out.println("\n--- TODOS LOS LIBROS ---");
            for (Libro libro : libros) {
                System.out.println(libro);
            }
        }
    }

    private void listarLibrosDisponibles() {
        List<Libro> libros = biblioteca.obtenerLibrosPorEstado(EstadoLibro.DISPONIBLE);
        if (libros.isEmpty()) {
            System.out.println("No hay libros disponibles.");
        } else {
            System.out.println("\n--- LIBROS DISPONIBLES ---");
            for (Libro libro : libros) {
                System.out.println(libro);
            }
        }
    }

    private void listarLibrosPrestados() {
        List<Libro> libros = biblioteca.obtenerLibrosPorEstado(EstadoLibro.PRESTADO);
        if (libros.isEmpty()) {
            System.out.println("No hay libros prestados.");
        } else {
            System.out.println("\n--- LIBROS PRESTADOS ---");
            for (Libro libro : libros) {
                System.out.println(libro);
            }
        }
    }

    private void listarLibrosReservados() {
        List<Libro> libros = biblioteca.obtenerLibrosPorEstado(EstadoLibro.RESERVADO);
        if (libros.isEmpty()) {
            System.out.println("No hay libros reservados.");
        } else {
            System.out.println("\n--- LIBROS RESERVADOS ---");
            for (Libro libro : libros) {
                System.out.println(libro);
            }
        }
    }
}