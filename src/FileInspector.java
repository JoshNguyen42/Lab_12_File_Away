// java
import javax.swing.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileInspector {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser(Paths.get("src").toFile());
        chooser.setDialogTitle("Select a text file to inspect");
        int result = chooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting.");
            return;
        }

        File selected = chooser.getSelectedFile();
        Path p = selected.toPath();

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        System.out.println("Reading file: " + selected.getName());
        try (BufferedReader br = Files.newBufferedReader(p)) {
            String line;
            while ((line = br.readLine()) != null) {
                lineCount++;
                System.out.println(line);
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    wordCount += trimmed.split("\\s+").length;
                }
                charCount += line.length(); // does not include newline chars
            }
            System.out.println();
            System.out.println("Summary Report");
            System.out.println("File: " + selected.getName());
            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}