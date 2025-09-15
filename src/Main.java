import java.util.Scanner;
import ejercicio1.Billetera;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Billetera billetera = new Billetera(0.0);
        MenuManager menu = new MenuManager(billetera, scanner);

        menu.mostrarMenuPrincipal();

    }
}
