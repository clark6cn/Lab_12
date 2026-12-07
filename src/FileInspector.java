import javax.swing.JFileChooser;
import java.io.*;
import java.nio.file.*;

public class FileInspector {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File("src"));

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            Path file = selectedFile.toPath();

            try (BufferedReader reader = Files.newBufferedReader(file)) {
                String line;

                while ((line = reader.readLine()) != null) {
                    System.out.println(line);

                    lineCount++;
                    charCount += line.length();

                    if (!line.trim().isEmpty()) {
                        wordCount += line.trim().split("\\s+").length;
                    }
                }

                System.out.println("\nFile Summary");
                System.out.println("-------------------------");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);

            } catch (IOException e) {
                System.out.println("Error reading file.");
                e.printStackTrace();
            }
        } else {
            System.out.println("No file selected.");
        }
    }
}
