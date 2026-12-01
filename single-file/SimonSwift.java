import swiftbot.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/*
 * Simon Swift - Formative Task 2
 *
 * Run on the SwiftBot with:
 *   java -cp SwiftBot-API-6.0.0.jar SimonSwift.java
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

// ---------------------------------------------------------------
// Junaid - GameController
// Runs the game: rounds, score, and when the game ends
// ---------------------------------------------------------------
class GameController {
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

// ---------------------------------------------------------------
// Faris - SequenceManager
// Makes the random sequence and checks the player's presses
// ---------------------------------------------------------------
class SequenceManager {
    String[] colours = {"RED", "GREEN", "BLUE", "YELLOW"};
    ArrayList<String> sequence = new ArrayList<String>();
    Random random = new Random();

    // Picks a random colour
    public String generateRandomColour() {
        int number = random.nextInt(4); // 0, 1, 2 or 3
        return colours[number];
    }

    // Adds one new colour to the end of the sequence
    public void addRandomColour() {
        sequence.add(generateRandomColour());
    }

    public String getColour(int position) {
        return sequence.get(position);
    }

    public int getLength() {
        return sequence.size();
    }

    // Returns true if the press is correct, false if it is wrong
    public boolean checkInput(int position, String pressed) {
        if (sequence.get(position).equals(pressed)) {
            return true;
        } else {
            return false;
        }
    }
}

// ---------------------------------------------------------------
// Neel - SwiftBotHardware
// Controls the LEDs, buttons and wheels
// ---------------------------------------------------------------
class SwiftBotHardware {
    SwiftBotAPI bot;

    // The colour of the last button pressed ("" means none yet).
    //
    // Why "volatile"? The buttons are handled by the SwiftBot in the
    // background, separately from our main program. Without "volatile",
    // Java is allowed to keep its own copy of this variable inside the
    // while loop in readButton(), and might never notice a button was
    // pressed. "volatile" tells Java to always check the latest value.
    volatile String pressed = "";

    public SwiftBotHardware() {
        bot = SwiftBotAPI.INSTANCE;

        // Pair each button with a colour
        bot.enableButton(Button.A, () -> pressed = "RED");
        bot.enableButton(Button.B, () -> pressed = "GREEN");
        bot.enableButton(Button.X, () -> pressed = "BLUE");
        bot.enableButton(Button.Y, () -> pressed = "YELLOW");
    }

    // Gives the RGB values for a colour
    public int[] getRGB(String colour) {
        if (colour.equals("RED")) {
            return new int[] {255, 0, 0};
        } else if (colour.equals("GREEN")) {
            return new int[] {0, 255, 0};
        } else if (colour.equals("BLUE")) {
            return new int[] {0, 0, 255};
        } else {
            return new int[] {255, 255, 0}; // YELLOW
        }
    }

    // Gives the LED paired with a colour
    public Underlight getLED(String colour) {
        if (colour.equals("RED")) {
            return Underlight.FRONT_LEFT;
        } else if (colour.equals("GREEN")) {
            return Underlight.FRONT_RIGHT;
        } else if (colour.equals("BLUE")) {
            return Underlight.BACK_LEFT;
        } else {
            return Underlight.BACK_RIGHT; // YELLOW
        }
    }

    // Blinks the LED for one colour
    public void displayColour(String colour) {
        bot.setUnderlight(getLED(colour), getRGB(colour));
        wait(700);
        bot.disableUnderlights();
        wait(300);
    }

    // Waits for a button press and returns its colour
    public String readButton() {
        pressed = "";
        while (pressed.equals("")) {
            wait(20);
        }
        String colour = pressed;

        // Light the paired LED so the player sees their press
        bot.setUnderlight(getLED(colour), getRGB(colour));
        wait(300);
        bot.disableUnderlights();

        pressed = ""; // ignore any extra presses during the flash
        System.out.println("You pressed " + colour);
        return colour;
    }

    // Turns all 4 game LEDs on in one colour
    public void allLEDsOn(String colour) {
        bot.setUnderlight(Underlight.FRONT_LEFT, getRGB(colour));
        bot.setUnderlight(Underlight.FRONT_RIGHT, getRGB(colour));
        bot.setUnderlight(Underlight.BACK_LEFT, getRGB(colour));
        bot.setUnderlight(Underlight.BACK_RIGHT, getRGB(colour));
    }

    public void ledsOff() {
        bot.disableUnderlights();
    }

    // Moves the wheels. Speed is from -100 to 100.
    public void move(int leftSpeed, int rightSpeed, int time) {
        bot.move(leftSpeed, rightSpeed, time);
    }

    public void stopWheels() {
        bot.stopMove();
    }

    // Pauses the program for a number of milliseconds
    public void wait(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            // ignore
        }
    }

    // Tests every LED and button
    public void testHardware() {
        String[] colours = {"RED", "GREEN", "BLUE", "YELLOW"};

        System.out.println("LED test: each LED should light up in its colour.");
        for (int i = 0; i < colours.length; i++) {
            System.out.println(colours[i] + " on " + getLED(colours[i]));
            displayColour(colours[i]);
        }

        System.out.println("Button test: press A, B, X and Y.");
        boolean red = false, green = false, blue = false, yellow = false;
        while (!(red && green && blue && yellow)) {
            String colour = readButton();
            if (colour.equals("RED")) red = true;
            if (colour.equals("GREEN")) green = true;
            if (colour.equals("BLUE")) blue = true;
            if (colour.equals("YELLOW")) yellow = true;
        }
        System.out.println("All buttons and LEDs work!");
    }

    // Stops the wheels and turns everything off
    public void stop() {
        try {
            bot.stopMove();
            bot.disableUnderlights();
            bot.disableAllButtons();
        } catch (Exception e) {
            // already stopped
        }
    }
}

// ---------------------------------------------------------------
// Emad - CelebrationController
// V-shaped dive when the score is 5 or more
// ---------------------------------------------------------------
class CelebrationController {
    SwiftBotHardware hardware;
    Random random = new Random();

    // CALIBRATION: change these after testing on your SwiftBot
    // Time (ms) to travel 30 cm at speed 100
    int timeFor30cmAt100 = 750;
    // Time (ms) to turn at the bottom of the V
    int turnTime = 900;

    public CelebrationController(SwiftBotHardware hardware) {
        this.hardware = hardware;
    }

    // Speed formula from the brief
    public int calculateSpeed(int score) {
        if (score < 5) {
            return 40;
        } else if (score >= 10) {
            return 100;
        } else {
            return score * 10;
        }
    }

    // Blinks the 4 colours in a random order
    public void blinkRandomColours() {
        ArrayList<String> colours = new ArrayList<String>();
        colours.add("RED");
        colours.add("GREEN");
        colours.add("BLUE");
        colours.add("YELLOW");

        // Take colours out at random until none are left
        while (colours.size() > 0) {
            int index = random.nextInt(colours.size());
            String colour = colours.remove(index);

            hardware.allLEDsOn(colour);
            hardware.wait(400);
            hardware.ledsOff();
            hardware.wait(200);
        }
    }

    public void celebrate(int score) {
        int speed = calculateSpeed(score);

        // Slower speed = more time needed to cover 30 cm
        int armTime = timeFor30cmAt100 * 100 / speed;

        System.out.println("Celebration dive at speed " + speed + "!");

        blinkRandomColours();                     // before moving
        try {
            hardware.move(speed, speed, armTime); // first arm of the V
            hardware.move(50, -50, turnTime);     // turn
            hardware.move(speed, speed, armTime); // second arm of the V
        } finally {
            hardware.stopWheels();                // always stop, even if there is an error
        }
        blinkRandomColours();                     // after moving
    }
}

// ---------------------------------------------------------------
// Sayed - ConsoleUI
// Messages and keyboard input
// ---------------------------------------------------------------
class ConsoleUI {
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
