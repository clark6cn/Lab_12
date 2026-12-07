import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
import java.nio.file.*;

public class DataSaver {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();

        boolean done = false;
        int id = 1;

        do {
            String firstName = SafeInput.getNonZeroLenString(in, "Enter first name");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter last name");

            String idNumber = String.format("%06d", id);

            String email = SafeInput.getNonZeroLenString(in, "Enter email");
            int birthYear = SafeInput.getRangedInt(in, "Enter birth year", 1000, 9999);

            String record = firstName + ", " + lastName + ", " +
                    idNumber + ", " + email + ", " + birthYear;

            records.add(record);
            id++;

            done = SafeInput.getYNConfirm(in, "Are you done entering records?");

        } while (!done);

        String fileName = SafeInput.getNonZeroLenString(in, "Enter file name");

        if (!fileName.endsWith(".csv")) {
            fileName += ".csv";
        }

        Path file = Paths.get("src", fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (String record : records) {
                writer.write(record);
                writer.newLine();
            }

            System.out.println("File saved successfully!");
            System.out.println("Records saved: " + records.size());

        } catch (IOException e) {
            System.out.println("Error saving file.");
            e.printStackTrace();
        }
    }
}
