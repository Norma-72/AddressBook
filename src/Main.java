import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AddressBook miAgenda = new AddressBook();
        Scanner entrada = new Scanner(System.in);
        miAgenda.load();

        int opcion = 0;
        while (opcion != 4) {
            System.out.println("\n--- AddressBook ---");
            System.out.println("1. Ver contactos");
            System.out.println("2. Agregar contacto");
            System.out.println("3. Borrar contacto");
            System.out.print("Elige una opción: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            if (opcion == 1) {
                miAgenda.list();
            } else if (opcion == 2) {
                System.out.print("Escribe el teléfono: ");
                String tel = entrada.nextLine();
                System.out.print("Escribe el nombre: ");
                String nom = entrada.nextLine();
                miAgenda.create(tel, nom);
            } else if (opcion == 3) {
                System.out.print("Escribe el teléfono a borrar: ");
                String tel = entrada.nextLine();
                miAgenda.delete(tel);
            }
        }
        System.out.println("¡Adiós!");
    }
}