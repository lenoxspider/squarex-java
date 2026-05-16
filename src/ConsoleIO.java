import java.util.Scanner;

public final class ConsoleIO {
    private final Scanner scanner;

    public ConsoleIO(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readIntInRange(String prompt, int minInclusive, int maxInclusive) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println("Please enter a valid number.");
                continue;
            }

            int value = scanner.nextInt();
            scanner.nextLine();
            if (value < minInclusive || value > maxInclusive) {
                System.out.println("Please enter a number between " + minInclusive + " and " + maxInclusive + ".");
                continue;
            }
            return value;
        }
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            String value = readLine(prompt + " (y/n): ").trim().toLowerCase();
            if (value.equals("y") || value.equals("yes")) return true;
            if (value.equals("n") || value.equals("no")) return false;
            System.out.println("Please type y or n.");
        }
    }
}

