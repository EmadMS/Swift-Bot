import swiftbot.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

//Simon Swift - Formative Task 2
//
//This is the file with main - it starts the game.
//
//Colours, LEDs and buttons:
//RED    - FRONT_LEFT  - button A
//GREEN  - FRONT_RIGHT - button B
//BLUE   - BACK_LEFT   - button X
//YELLOW - BACK_RIGHT  - button Y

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

//Junaid - GameController
//Runs the game: rounds, score, and when the game ends

//My class GameController inherits all the other classes for it to be able to start end and run the game
class GameController {
    SequenceManager sequenceManager;
    SwiftBotHardware hardware;
    ConsoleUI ui;
    CelebrationController celebration;

    int score = 0;
    int round = 0;
// all classes have been inherited at this point which allows the game controller to control when each should perform 
    public GameController(SequenceManager sequenceManager, SwiftBotHardware hardware,
                          ConsoleUI ui, CelebrationController celebration) {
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
            // Add one new colour each round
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

                // Every 5th round, ask to continue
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

// Faris - SequenceManager
// makes the random sequence and checks the player's presses

class SequenceManager {
    String[] colours = {"RED", "GREEN", "BLUE", "YELLOW"};
    ArrayList<String> sequence = new ArrayList<String>();
    Random random = new Random();

    // picks a random colour
    public String generateRandomColour() {
        int number = random.nextInt(4); // 0, 1, 2 or 3
        return colours[number];
    }

    // adds one new colour to the end of the sequence
    public void addRandomColour() {
        sequence.add(generateRandomColour());
    }

    public String getColour(int position) {
        return sequence.get(position);
    }

    public int getLength() {
        return sequence.size();
    }

    // returns true if the press is correct, false if it is wrong
    public boolean checkInput(int position, String pressed) {
        if (sequence.get(position).equals(pressed)) {
            return true;
        } else {
            return false;
        }
    }
}

// Neel - SwiftBotHardware
// Controls the LEDs, buttons and wheels

class SwiftBotHardware {
    SwiftBotAPI bot;
    /*
    Thsi script gives other classes easier access to the hardware of the robot
    through methods which are made to:
    --> Blink LEDs when needed (Turn on / off)
    --> Automatically links buttons to their associated colour
    --> Also lets the classes have acess to the robot's wheels
    */ 
    
    volatile String pressed = ""; // empty string whIch is listening for an input

    public SwiftBotHardware() {
        bot = SwiftBotAPI.INSTANCE;

        // This part links the buttons to a specific colour
        bot.enableButton(Button.A, () -> pressed = "RED");
        bot.enableButton(Button.B, () -> pressed = "GREEN");
        bot.enableButton(Button.X, () -> pressed = "BLUE");
        bot.enableButton(Button.Y, () -> pressed = "YELLOW");
    }

 // This method takes in the colour when used and returns a RBG value.
    public int[] getRGB(String colour) {
        if (colour.equals("RED")) {
            return new int[] {255, 0, 0};
        } else if (colour.equals("GREEN")) {
            return new int[] {0, 255, 0};
        } else if (colour.equals("BLUE")) {
            return new int[] {0, 0, 255};
        } else {
            return new int[] {255, 255, 0};
        }
    }

 // This method returns the correct position depending on colour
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

 // Shows the colour based on what's inputted in the paramter.
    public void displayColour(String colour) {
        bot.setUnderlight(getLED(colour), getRGB(colour));
        wait(700);
        bot.disableUnderlights();
        wait(300);
    }

 // Listens for the user's input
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

 // Turns on all LEDs
    public void allLEDsOn(String colour) {
        bot.setUnderlight(Underlight.FRONT_LEFT, getRGB(colour));
        bot.setUnderlight(Underlight.FRONT_RIGHT, getRGB(colour));
        bot.setUnderlight(Underlight.BACK_LEFT, getRGB(colour));
        bot.setUnderlight(Underlight.BACK_RIGHT, getRGB(colour));
    }

    public void ledsOff() {
        bot.disableUnderlights();
    }

 // moves the swiftbot
    public void move(int leftSpeed, int rightSpeed, int time) {
        bot.move(leftSpeed, rightSpeed, time);
    }

    public void stopWheels() {
        bot.stopMove();
    }

 // Pauses the program ( miliseconds)
    public void wait(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            // ignore anything else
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

    // Stops everything
    public void stop() {
        try {
            bot.stopMove();
            bot.disableUnderlights();
            bot.disableAllButtons();
        } catch (Exception e) {
           
        }
    }
}

// Emad - CelebrationController
// V-shaped dive when the score is 5 or more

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
        blinkRandomColours();                     // The movement is designed according to the flowchart and the brief provided
    }
}

// Sayed - ConsoleUI
// Messages and keyboard input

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

    // Keeps asking until the user types Yes or No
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
