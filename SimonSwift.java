/*
 * Simon Swift - Formative Task 2
 *
 * This is the file with main - it starts the game.
 *
 * Compile all six files on the SwiftBot with:
 *   javac -cp SwiftBot-API-6.0.0.jar *.java
 * Then run with:
 *   java -cp SwiftBot-API-6.0.0.jar:. SimonSwift
 *
 * Colours, LEDs and buttons:
 *   RED    - FRONT_LEFT  - button A
 *   GREEN  - FRONT_RIGHT - button B
 *   BLUE   - BACK_LEFT   - button X
 *   YELLOW - BACK_RIGHT  - button Y
 */
public class SimonSwift {
    public static void main(String[] args) {
        SwiftBotHardware hardware = new SwiftBotHardware();
        SequenceManager sequenceManager = new SequenceManager();
        ConsoleUI ui = new ConsoleUI();
        CelebrationController celebration = new CelebrationController(hardware);

        // Optional hardware test before playing
        if (ui.askYesNo("Test the buttons and LEDs first? (y/n): ")) {
            hardware.testHardware();
        }

        GameController game = new GameController(sequenceManager, hardware, ui, celebration);
        game.startGame();

        System.exit(0);
    }
}
