import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class DataSaver {

    public static void main(String[] args) {

        ArrayList<String> records = new ArrayList<>();
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\n--- Enter New Record ---");

            String firstName = SafeInput.getNonZeroLenString("Enter First Name");
            String lastName = SafeInput.getNonZeroLenString("Enter Last Name");

            int id = SafeInput.getRangedInt("Enter ID Number (1–999999)", 1, 999999);
            String idFormatted = String.format("%06d", id);

            String email = SafeInput.getNonZeroLenString("Enter Email");

            int birthYear = SafeInput.getRangedInt("Enter Year of Birth (1000B–2100)", 1000, 2100);

            String record = firstName + ", "
                    + lastName + ", "
                    + idFormatted + ", "
                    + email + ", "
                    + birthYear;

            records.add(record);

            keepGoing = SafeInput.getYNConfirm("Add another record? (Y/N)");
        }

        String fileName = SafeInput.getNonZeroLenString("Enter output filename (without extension)") + ".csv";

        try (FileWriter file = new FileWriter(fileName)) {
            for (String r : records) {
                file.write(r + System.lineSeparator());
            }
        } catch (IOException e) {
            System.err.println("Failed to write file `" + fileName + "`: " + e.getMessage());
        }
    }
}
