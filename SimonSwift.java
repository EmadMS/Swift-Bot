import java.util.Scanner;

/** Application entry point for desktop simulation. */
public class SimonSwift {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ConsoleUI ui = new ConsoleUI(scanner);
        SwiftBotHardware hardware =
                new ConsoleSwiftBotSimulator(scanner);

        SequenceManager sequenceManager =
                new SequenceManager(ColourButtonMap.createDefault());

        CelebrationController celebration =
                new CelebrationController(hardware);

        GameController game =
                new GameController(sequenceManager, hardware, ui, celebration);

        ui.displayWelcome();
        game.startGame();

        // Scanner is shared by the UI and simulator; close once, here.
        scanner.close();
    }
}
