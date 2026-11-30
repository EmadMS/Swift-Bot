import java.util.Scanner;

/** Console input/output for the game. */
public class ConsoleUI {
    private final Scanner scanner;

    public ConsoleUI(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException("Scanner cannot be null.");
        }
        this.scanner = scanner;
    }

    public void displayWelcome() {
        System.out.println("================================");
        System.out.println("          SIMON SWIFT");
        System.out.println("================================");
        System.out.println("Repeat the colour sequence using A, B, X and Y.");
        System.out.println("Desktop mode: keyboard input simulates SwiftBot buttons.");
    }

    public void displayRoundInfo(int round, int score) {
        System.out.println();
        System.out.println("--------------------------------");
        System.out.println("Round: " + round + " | Score: " + score);
        System.out.println("--------------------------------");
    }

    public void displayRepeatInstruction() {
        System.out.println("Now repeat the sequence using the buttons.");
    }

    public boolean askToContinue() {
        while (true) {
            System.out.print("You completed round 5/10/15/... Continue? (Y/N): ");
            String answer = scanner.nextLine().trim().toUpperCase();
            if ("Y".equals(answer)) return true;
            if ("N".equals(answer)) return false;
            System.out.println("Please enter Y or N.");
        }
    }

    public void displayGameOver() {
        System.out.println("Game Over!");
    }

    public void displayQuitMessage() {
        System.out.println("See you again champ!");
    }

    public void displayFinalResult(int score, int lastRound) {
        System.out.println();
        System.out.println("========== FINAL RESULT ==========");
        System.out.println("Last score: " + score);
        System.out.println("Game round: " + lastRound);
        System.out.println("================================");
    }
}
