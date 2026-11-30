/** Coordinates sequence display, user input, score and game termination. */
public class GameController {
    private final SequenceManager sequenceManager;
    private final SwiftBotHardware hardware;
    private final ConsoleUI ui;
    private final CelebrationController celebration;

    private int score = 0;
    private int lastRound = 0;

    public GameController(SequenceManager sequenceManager,
                         SwiftBotHardware hardware,
                         ConsoleUI ui,
                         CelebrationController celebration) {
        this.sequenceManager = sequenceManager;
        this.hardware = hardware;
        this.ui = ui;
        this.celebration = celebration;
    }

    public void startGame() {
        boolean gameOver = false;
        boolean playerQuit = false;

        try {
            while (!gameOver && !playerQuit) {
                sequenceManager.addRandomColour();
                int round = sequenceManager.getSequenceLength();
                lastRound = round;

                // Required: display round and score at the start of every round.
                ui.displayRoundInfo(round, score);

                // Show the complete growing sequence.
                for (GameColour colour : sequenceManager.getSequence()) {
                    hardware.displayColour(colour);
                }

                ui.displayRepeatInstruction();

                // Read and validate each button in order.
                for (int i = 0; i < sequenceManager.getSequenceLength(); i++) {
                    GameButton pressed = hardware.readButton();

                    if (!sequenceManager.isCorrectAt(i, pressed)) {
                        gameOver = true;
                        break;
                    }
                }

                if (gameOver) {
                    break;
                }

                // Score increases only after the entire sequence is correct.
                score++;

                // Ask only after successful completion of every fifth round.
                if (round % 5 == 0 && !ui.askToContinue()) {
                    playerQuit = true;
                }
            }

            if (gameOver) {
                ui.displayGameOver();
            } else if (playerQuit) {
                ui.displayQuitMessage();
            }

            ui.displayFinalResult(score, lastRound);

            if (score >= 5) {
                celebration.performCelebration(score);
            }
        } finally {
            hardware.stop();
        }
    }
}
