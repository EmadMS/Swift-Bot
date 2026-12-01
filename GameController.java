// Junaid - GameController
// Runs the game: rounds, score, and when the game ends

public class GameController {
    SequenceManager sequenceManager;
    SwiftBotHardware hardware;
    ConsoleUI ui;
    CelebrationController celebration;

    int score = 0;
    int round = 0;

    public GameController(SequenceManager sequenceManager, SwiftBotHardware hardware,
                          ConsoleUI ui, CelebrationController celebration) {
        this.sequenceManager = sequenceManager;
        this.hardware = hardware;
        this.ui = ui;
        this.celebration = celebration;
    }

    public void startGame() {
        ui.showWelcome();

        boolean gameOver = false;
        boolean playerQuit = false;

        while (gameOver == false && playerQuit == false) {
            // Add one new colour each round
            sequenceManager.addRandomColour();
            round = sequenceManager.getLength();

            ui.showRoundInfo(round, score);

            // Show the sequence on the LEDs
            for (int i = 0; i < sequenceManager.getLength(); i++) {
                hardware.displayColour(sequenceManager.getColour(i));
            }

            // Player repeats the sequence
            System.out.println("Your turn!");
            for (int i = 0; i < sequenceManager.getLength(); i++) {
                String pressed = hardware.readButton();
                if (sequenceManager.checkInput(i, pressed) == false) {
                    gameOver = true;
                    break;
                }
            }

            if (gameOver == false) {
                score = score + 1;
                System.out.println("Correct!");

                // Every 5th round, ask to continue
                if (round % 5 == 0) {
                    if (ui.askToContinue() == false) {
                        playerQuit = true;
                    }
                }
            }
        }

        if (gameOver == true) {
            System.out.println("Game Over!");
        } else {
            System.out.println("See you again champ!");
        }

        ui.showFinalResult(score, round);

        if (score >= 5) {
            celebration.celebrate(score);
        }

        hardware.stop();
    }
}
