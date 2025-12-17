package util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String DATA = "data/";

    private static void ensure() {
        new File(DATA).mkdirs();
        try {
            new File(DATA + "students.txt").createNewFile();
            new File(DATA + "courses.txt").createNewFile();
            new File(DATA + "registrations.txt").createNewFile();
        } catch (IOException ignored) {}
    }

    public static List<String> read(String file) {
        ensure();
        List<String> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(DATA + file))) {
            String line;
            while ((line = br.readLine()) != null)
                if (!line.trim().isEmpty()) list.add(line);
        } catch (IOException e) {
            System.out.println("Error reading " + file);
        }
        return list;
    }

    public static void write(String file, List<String> lines) {
        ensure();
        try (PrintWriter pw = new PrintWriter(new FileWriter(DATA + file))) {
            for (String s : lines) pw.println(s);
        } catch (IOException e) {
            System.out.println("Error saving " + file);
        }
    }
}