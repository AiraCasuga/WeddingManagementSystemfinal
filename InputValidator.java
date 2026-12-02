
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputValidator {

    private Scanner scanner;

    public InputValidator(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readNonEmpty(String prompt) {

        while (true) {

            System.out.print(prompt);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    public int readInt(String prompt, int min) {

        while (true) {

            System.out.print(prompt);

            try {

                int value = Integer.parseInt(
                    scanner.nextLine().trim()
                );

                if (value >= min) {
                    return value;
                }

            } catch (NumberFormatException ignored) {
            }

            System.out.println(
                "Please enter a valid whole number (minimum " + min + ")."
            );
        }
    }

    public double readDouble(String prompt, double min) {

        while (true) {

            System.out.print(prompt);

            try {

                double value = Double.parseDouble(
                    scanner.nextLine().trim()
                );

                if (Double.isFinite(value) && value >= min) {
                    return value;
                }

            } catch (NumberFormatException ignored) {
            }

            System.out.println(
                "Please enter a valid amount (minimum " + min + ")."
            );
        }
    }

    public LocalDate readDate(String prompt) {

        while (true) {

            System.out.print(prompt + " (YYYY-MM-DD): ");

            try {

                LocalDate date = LocalDate.parse(
                    scanner.nextLine().trim()
                );

                if (!date.isBefore(LocalDate.now())) {
                    return date;
                }

                System.out.println("Date cannot be in the past.");

            } catch (DateTimeParseException e) {

                System.out.println(
                    "Invalid date format. Example: 2027-05-20"
                );
            }
        }
    }

    public int readChoice(String prompt, int min, int max) {

        while (true) {

            int value = readInt(prompt, min);

            if (value <= max) {
                return value;
            }

            System.out.println(
                "Please choose from " + min + " to " + max + "."
            );
        }
    }

    // GMAIL VALIDATION
    public static boolean isValidGmail(String email) {

        return email != null &&
            email.matches("^[A-Za-z0-9._%+-]+@gmail\\.com$");
    }

    // PHONE NUMBER VALIDATION
    public static boolean isValidPhoneNumber(String phoneNumber) {

        return phoneNumber != null &&
            phoneNumber.matches("^09[0-9]{9}$");
    }
}