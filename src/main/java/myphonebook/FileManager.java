package myphonebook;

import java.io.*;

public class FileManager {
    public static void save(Contact c) {
        try (FileWriter fw = new FileWriter("contacts.txt", true)) {
            fw.write(c.toFile() + "\n");
        } catch (Exception e) {
            System.out.println("Error saving");
        }
    }

    public static String readAll() {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader("contacts.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 2) {
                    sb.append("Name: ").append(p[0]).append("\nPhone: ").append(p[1]).append("\n\n");
                }
            }
        } catch (Exception e) {
            return "No contacts found.";
        }
        return sb.toString();
    }
}