package app;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class AddressBook {
    private final Map<String, String> contacts = new HashMap<>();

    public void load(String filePath) {
        File f = new File(filePath);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",", 2);
                if (parts.length == 2) {
                    String number = parts[0].trim();
                    String name = parts[1].trim();
                    if (!number.isEmpty() && !name.isEmpty()) {
                        contacts.put(number, name);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al cargar contactos: " + e.getMessage());
        }
    }

    public void save(String filePath) {
        File f = new File(filePath);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f, StandardCharsets.UTF_8, false))) {
            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                bw.write(entry.getKey() + "," + entry.getValue());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error al guardar contactos: " + e.getMessage());
        }
    }

    public void list() {
        System.out.println("Contactos:");
        if (contacts.isEmpty()) {
            System.out.println("(sin contactos)");
            return;
        }
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public boolean create(String number, String name) {
        if (number == null || number.isBlank() || name == null || name.isBlank()) return false;
        contacts.put(number.trim(), name.trim());
        return true;
    }

    public boolean delete(String number) {
        if (number == null || number.isBlank()) return false;
        return contacts.remove(number.trim()) != null;
    }
}

