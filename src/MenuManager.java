import java.util.Scanner;
import ejercicio1.Billetera;

public class MenuManager {
    private Scanner scanner;
    private Billetera billetera;

    public MenuManager(Billetera billetera, Scanner scanner) {
        this.billetera = billetera;
        this.scanner = scanner;
    }

    public void mostrarMenuPrincipal() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n=== SISTEMA DE EJERCICIOS ===");
            System.out.println("1. Ejercicio 1 (Billetera)");
            System.out.println("2. Ejercicio 2");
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
}
