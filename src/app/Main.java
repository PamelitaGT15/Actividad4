package app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final String FILE = "contacts.csv";
        AddressBook book = new AddressBook();
        book.load(FILE);

        Scanner sc = new Scanner(System.in, "UTF-8");

        boolean run = true;

        while (run) {
            System.out.println("\n===== Agenda Telefónica =====");
            System.out.println("1) Listar contactos");
            System.out.println("2) Crear contacto");
            System.out.println("3) Borrar contacto");
            System.out.println("4) Guardar cambios");
            System.out.println("5) Salir");
            System.out.print("Elige una opción: ");

            String opt = sc.nextLine().trim();

            switch (opt) {
                case "1":
                    book.list();
                    break;
                case "2":
                    System.out.print("Número: ");
                    String number = sc.nextLine();
                    System.out.print("Nombre: ");
                    String name = sc.nextLine();
                    if (book.create(number, name)) {
                        System.out.println("Contacto guardado.");
                    } else {
                        System.out.println("Datos inválidos. Intenta de nuevo.");
                    }
                    break;
                case "3":
                    System.out.print("Número a eliminar: ");
                    String del = sc.nextLine();
                    if (book.delete(del)) {
                        System.out.println("Contacto eliminado.");
                    } else {
                        System.out.println("No existe ese número.");
                    }
                    break;
                case "4":
                    book.save(FILE);
                    System.out.println("Cambios guardados en " + FILE);
                    break;
                case "5":
                    // Al salir, guarda automáticamente
                    book.save(FILE);
                    System.out.println("Guardado y salida.");
                    run = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}
