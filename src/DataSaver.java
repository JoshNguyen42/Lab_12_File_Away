// java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;

public class DataSaver {
    public static void main(String[] args) {
        ArrayList<String> records = new ArrayList<>();
        int nextId = 1;

        System.out.println("Enter record data (CSV will be created).");

        do {
            String first = SafeInput.getString("First Name:");
            String last = SafeInput.getString("Last Name:");
            int rawId = SafeInput.getInt("ID Number (numeric, will be formatted to 6 digits):", 1, Integer.MAX_VALUE);
            String idStr = String.format("%06d", rawId);
            String email = SafeInput.getEmail("Email:");
            int currentYear = LocalDate.now().getYear();
            int yob = SafeInput.getInt("Year of Birth (4-digit):", 1900, currentYear);

            String record = String.join(", ", first, last, idStr, email, Integer.toString(yob));
            records.add(record);
            nextId++;

        } while (SafeInput.getYNConfirm("Add another record?"));

        String filename = SafeInput.getString("Enter output filename (without extension):");
        if (!filename.toLowerCase().endsWith(".csv")) {
            filename += ".csv";
        }
        Path out = Paths.get("src").resolve(filename);

        try {
            Files.createDirectories(out.getParent());
            Files.write(out, records, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Saved " + records.size() + " records to " + out.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}