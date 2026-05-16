import java.util.Scanner;

public class SquareXApp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleIO io = new ConsoleIO(scanner);

            int size = io.readIntInRange("Enter square size (1-15): ", 1, 15);

            String charInput = io.readLine("Enter a character (default: x): ").trim();
            char ch = charInput.isEmpty() ? 'x' : charInput.charAt(0);

            boolean hollow = io.readYesNo("Hollow square?");

            System.out.println();
            String out = hollow ? SquarePattern.hollow(size, ch) : SquarePattern.filled(size, ch);
            System.out.println(out);
        }
    }
}

