package util;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileUtil {

    // 📖 Read File
    public static List<String> readFile(String path) {
        try {
            return Files.readAllLines(Paths.get(path));
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    // ➕ Append Line
    public static void appendLine(String path, String line) {
        try {
            Files.write(Paths.get(path),
                    Arrays.asList(line),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ❌ Delete Product (Set quantity to 0 instead of removing)
    public static void deleteLine(String path, String keyword) {
        try {
            List<String> lines = Files.readAllLines(Paths.get(path));
            List<String> updated = new ArrayList<>();

            for (String line : lines) {
                String[] parts = line.split(",");

                if (parts.length >= 3) {
                    String name = parts[0].trim();
                    String price = parts[1].trim();

                    if (name.equalsIgnoreCase(keyword)) {
                        updated.add(name + "," + price + ",0");
                    } else {
                        updated.add(line);
                    }
                } else {
                    updated.add(line);
                }
            }

            Files.write(Paths.get(path), updated, StandardOpenOption.TRUNCATE_EXISTING);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 🔄 UPDATE PRODUCT QUANTITY (THIS WAS MISSING OR NOT COMPILED)
    public static void updateQuantity(String path, String productName, int newQty) {
        try {
            List<String> lines = Files.readAllLines(Paths.get(path));
            List<String> updated = new ArrayList<>();

            for (String line : lines) {
                String[] parts = line.split(",");

                if (parts.length >= 3) {
                    String name = parts[0].trim();
                    String price = parts[1].trim();

                    if (name.equalsIgnoreCase(productName)) {
                        updated.add(name + "," + price + "," + newQty);
                    } else {
                        updated.add(line);
                    }
                } else {
                    updated.add(line);
                }
            }

            Files.write(Paths.get(path), updated, StandardOpenOption.TRUNCATE_EXISTING);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
