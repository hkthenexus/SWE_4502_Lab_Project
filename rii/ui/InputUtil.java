package rii.ui;

import java.util.Scanner;

public final class InputUtil {
    private InputUtil() {}

    /**
     * Generic enum chooser:
     * - prints the enum values (so options are not hard coded)
     * - reads an int selection safely
     */
    public static <E extends Enum<E>> E chooseEnum(Scanner sc, String prompt, Class<E> enumClass) {
        E[] values = enumClass.getEnumConstants();

        while (true) {
            System.out.println(prompt);
            for (int i = 0; i < values.length; i++) {
                System.out.printf("  %d) %s%n", i + 1, pretty(values[i].name()));
            }
            System.out.print("Enter choice (1-" + values.length + "): ");

            String line = sc.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= values.length) {
                    return values[choice - 1];
                }
            } catch (NumberFormatException ignored) {}

            System.out.println("Invalid input. Please try again.\n");
        }
    }

    // Makes enum names easier to read
    private static String pretty(String raw) {
        return raw.replace('_', ' ').toLowerCase();
    }
}
