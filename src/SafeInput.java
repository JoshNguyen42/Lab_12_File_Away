// java
import java.util.Scanner;

public class SafeInput {
    private static final Scanner in = new Scanner(System.in);

    public static String getString(String prompt) {
        String s;
        do {
            System.out.print(prompt + " ");
            s = in.nextLine().trim();
        } while (s.isEmpty());
        return s;
    }

    public static int getInt(String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt + " ");
            String line = in.nextLine().trim();
            try {
                value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("Value must be between " + min + " and " + max + ".");
                    continue;
                }
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid integer. Try again.");
            }
        }
    }

    public static boolean getYNConfirm(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n) ");
            String resp = in.nextLine().trim().toLowerCase();
            if (resp.equals("y") || resp.equals("yes")) return true;
            if (resp.equals("n") || resp.equals("no")) return false;
            System.out.println("Please enter y or n.");
        }
    }

    public static String getEmail(String prompt) {
        while (true) {
            String email = getString(prompt);
            if (email.contains("@") && email.contains(".")) return email;
            System.out.println("Invalid email format. Try again.");
        }
    }
}