// Junaid - GameController
// Runs the game: rounds, score, and when the game ends

// My class GameController inherits all the other classes for it to be able to start end and run the game
public class GameController {
    SequenceManager sequenceManager;
    SwiftBotHardware hardware;
    ConsoleUI ui;
    CelebrationController celebration;

    int score = 0;
    int round = 0;
// all classes have been inherited at this point which allows the game controller to control when each should perform 
public GameController(SequenceManager sequenceManager, SwiftBotHardware hardware, ConsoleUI ui, CelebrationController celebration) {
        this.sequenceManager = sequenceManager;
        this.hardware = hardware;
        this.ui = ui;
        this.celebration = celebration;
    }

// void startGame() is a method which is used to start the game on the swiftbot
public void startGame() {
        ui.showWelcome();
        boolean gameOver = false;
        boolean playerQuit = false;

        // This while loops states if the game is not over and the player has not quit, it adds another colour to the sequences as well as showing the round number and score 
        while (gameOver == false && playerQuit == false) {
            sequenceManager.addRandomColour();
            round = sequenceManager.getLength();
            ui.showRoundInfo(round, score);

            // the for loops shows the sequence as the LED lights on the swiftbot
            for (int i = 0; i < sequenceManager.getLength(); i++) {
                hardware.displayColour(sequenceManager.getColour(i));
            }

            // the Player repeats the sequence
            System.out.println("Your turn!");
            for (int i = 0; i < sequenceManager.getLength(); i++) {
                String pressed = hardware.readButton();
                if (sequenceManager.checkInput(i, pressed) == false) {
                    gameOver = true;
                    break;
                }
            }
            // this if statement states if the game is not over then the score gets incremented by 1 as well the algorithm displaying correct 
            if (gameOver == false) {
                score = score + 1;
                System.out.println("Correct!");

                // Every 5th round, the player is asked if they want to continue 
                if (round % 5 == 0) {
                    if (ui.askToContinue() == false) {
                        playerQuit = true;
                    }
                }
            }
        }
        // this if statement states if the gameover is true the message Game over is displayed however, if the game is not over and the player quits, it displays see you again champ
        if (gameOver == true) {
            System.out.println("Game Over!");
        } else {
            System.out.println("See you again champ!");
        }

        ui.showFinalResult(score, round);
        // the celebration will happen if the score is greater or equal to 5 
        if (score >= 5) {
            celebration.celebrate(score);
        }

        hardware.stop();
    }
}
