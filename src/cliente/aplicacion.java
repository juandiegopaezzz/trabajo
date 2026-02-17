package cliente;

import fabrica.*;
import productos.*;

import java.util.Scanner;

public class aplicacion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MenuFactory factory = null;

        System.out.println("=== BIENVENIDO AL RESTAURANTE JUANITO ===");
        System.out.println("Seleccione el tipo de menu:");
        System.out.println("1. Vegetariano");
        System.out.println("2. Gourmet");
        System.out.println("3. Saludable");

        int tipoMenu = sc.nextInt();

        switch (tipoMenu) {
            case 1 -> factory = new MenuVegetarianoFactory();
            case 2 -> factory = new MenuGourmetFactory();
            case 3 -> factory = new MenuSaludableFactory();
            default -> {
                System.out.println("Opción inválida");
                return;
            }
        }

        Entrada entrada = factory.crearEntrada();
        PlatoPrincipal plato = factory.crearPlatoPrincipal();
        Bebida bebida = factory.crearBebida();
        Postre postre = factory.crearPostre();

        System.out.println("\nQue desesas consumir?");
        System.out.println("1. Entrada");
        System.out.println("2. Plato Principal");
        System.out.println("3. Bebida");
        System.out.println("4. Postre");

        int opcion = sc.nextInt();

        switch (opcion) {
            case 1 -> System.out.println("Usted eligio: " + entrada.getNombre());
            case 2 -> System.out.println("Usted eligio: " + plato.getNombre());
            case 3 -> System.out.println("Usted eligio: " + bebida.getNombre());
            case 4 -> System.out.println("Usted eligio: " + postre.getNombre());
            default -> System.out.println("Opcion invalida");
        }

        System.out.println("\nGracias por visitarnos");
    }
}
