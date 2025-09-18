import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase principal que implementa una agenda de contactos simple.
 * Permite añadir, mostrar y buscar contactos a través de un menú interactivo.
 *
 * @author David Pascual Lorenzo
 * @version 1.0
 */
public class Main {

    /**
     * Método principal que ejecuta la aplicación de agenda de contactos.
     * Presenta un menú interactivo con opciones para gestionar los contactos.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        ArrayList<Contacto> contactos = new ArrayList<>();

        do {
            try {
                // Mostrar menú de opciones
                System.out.println("------- Agenda de Contactos ------- ");
                System.out.println("1. Añadir Contacto");
                System.out.println("2. Mostrar Contacto");
                System.out.println("3. Buscar Contacto");
                System.out.println("4. Salir del programa");
                System.out.println("------------------------------------");
                System.out.println("Escribe la opccion que desees realizar: ");

                opcion = sc.nextInt();

                // Validar que la opción esté en el rango correcto
                if (opcion < 1 || opcion > 4) {
                    System.out.println("opcion invalida");
                }

                // Opción 1: Añadir nuevo contacto
                if (opcion == 1) {
                    System.out.println("Ingresa el nombre del contacto: ");
                    String nombre = sc.next();
                    System.out.println("Ingresa el telefono del contacto: ");
                    String telefono = sc.next();

                    Contacto contacto = new Contacto(nombre, telefono);
                    contactos.add(contacto);
                }

                // Opción 2: Mostrar todos los contactos
                if (opcion == 2) {
                    if (contactos.isEmpty()) {
                        System.out.println("Agenda vacia");
                    }

                    for (Contacto contacto2: contactos) {
                        System.out.println(contacto2);
                    }
                }

                // Opción 3: Buscar contacto por nombre
                if (opcion == 3) {
                    System.out.println("Ingresa el nombre del contacto: ");
                    String nombre3 = sc.next();

                    for (Contacto contacto2: contactos) {
                        if (contacto2.getNombre().equals(nombre3)) {
                            System.out.println(contacto2);
                        } else {
                            System.out.println("Contacto no encontrado");
                        }
                    }
                }

                // Opción 4: Salir del programa
                if (opcion == 4) {
                    System.out.println("Saliendo del programa");
                }

            } catch (InputMismatchException e) {
                System.out.println();
            }
        } while (opcion != 4);

        sc.close();
    }
}