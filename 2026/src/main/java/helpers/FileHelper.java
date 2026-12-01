package helpers;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileHelper {
    public static List<String> loadInput(int day) {
        return loadInput(day, false);
    }

    public  static List<String> loadInput(int day, boolean example) {
        try {
            String fileName = "/inputs/day" + String.format("%02d", day) + (example ? "-example" : "") + ".txt";
            System.out.println(fileName);
            Path filePath = Path.of(FileHelper.class.getResource(fileName).toURI());

            return Files.readAllLines(filePath);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
