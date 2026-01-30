import java.util.HashMap;
import java.util.Map;
import java.io.*;

public class AddressBook {
        HashMap<String, String> contactos = new HashMap<>();
        String archivo = "contacts.csv";


    public void load() {
        try {
            File f = new File(archivo);
            if (f.exists()) {
                BufferedReader lector = new BufferedReader(new FileReader(archivo));
                String linea;
                while ((linea = lector.readLine()) != null) {
                    String[] partes = linea.split(",");
                    contactos.put(partes[0], partes[1]);
                }
                lector.close();
            }
        } catch (Exception e) {
            System.out.println("Error al cargar datos.");
        }
    }

    public void save() {
        try {
            BufferedWriter escritor = new BufferedWriter(new FileWriter(archivo));
            for (Map.Entry<String, String> pareja : contactos.entrySet()) {
                escritor.write(pareja.getKey() + "," + pareja.getValue());
                escritor.newLine();
            }
            escritor.close();
        } catch (Exception e) {
            System.out.println("Error al guardar datos.");
        }
    }

    public void list() {
        System.out.println("--- Contactos ---");
        for (Map.Entry<String, String> pareja : contactos.entrySet()) {
            System.out.println(pareja.getKey() + " : " + pareja.getValue());
        }
    }

    public void create(String tel, String nombre) {
        contactos.put(tel, nombre);
        save(); // Guardamos el cambio de inmediato
    }

    public void delete(String tel) {
        contactos.remove(tel);
        save(); // Guardamos el cambio
    }
}