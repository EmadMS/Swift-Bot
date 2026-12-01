import java.util.Scanner;

// Sayed - ConsoleUI
// Messages and keyboard input

public class ConsoleUI {
    Scanner scanner = new Scanner(System.in);

    public void showWelcome() {
        System.out.println("===== SIMON SWIFT =====");
        System.out.println("Watch the lights, then repeat them with the buttons.");
        System.out.println("A = RED, B = GREEN, X = BLUE, Y = YELLOW");
    }

    public void showRoundInfo(int round, int score) {
        System.out.println();
        System.out.println("Round: " + round + "   Score: " + score);
    }

    public boolean askToContinue() {
        return askYesNo("Do you want to continue? (y/n): ");
    }

    // Keeps asking until the user types y or n
    public boolean askYesNo(String question) {
        while (true) {
            System.out.print(question);
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("y")) {
                return true;
            } else if (answer.equals("n")) {
                return false;
            } else {
                System.out.println("Invalid input, please type y or n.");
            }
        }
    }

    public void showFinalResult(int score, int round) {
        System.out.println("Final score: " + score);
        System.out.println("Last round: " + round);
    }
}
