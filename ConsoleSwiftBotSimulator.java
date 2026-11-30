import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 * Desktop simulator. Enter A/B/X/Y to imitate pressing SwiftBot buttons.
 * This class does not control a physical SwiftBot.
 */
public class ConsoleSwiftBotSimulator implements SwiftBotHardware {
    private final Scanner scanner;

    public ConsoleSwiftBotSimulator(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException("Scanner cannot be null.");
        }
        this.scanner = scanner;
    }

    @Override
    public void displayColour(GameColour colour) {
        System.out.println("LED blink: " + colour);
        try {
            Thread.sleep(650);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public GameButton readButton() {
        while (true) {
            System.out.print("Press button A, B, X or Y: ");
            String input = scanner.nextLine().trim().toUpperCase();

            try {
                return GameButton.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid button. Enter A, B, X or Y.");
            }
        }
    }

    @Override
    public void blinkGameColoursRandomly() {
        List<GameColour> colours = new ArrayList<GameColour>();
        Collections.addAll(colours, GameColour.values());
        Collections.shuffle(colours);

        System.out.println("Celebration colour sequence:");
        for (GameColour colour : colours) {
            displayColour(colour);
        }
    }

    @Override
    public void moveVArm(int distanceCm, int speed, int turnDegrees) {
        System.out.println("[SIMULATION ONLY] Move " + distanceCm
                + " cm at speed " + speed
                + ", then turn " + turnDegrees + " degrees.");
    }

    @Override
    public void stop() {
        System.out.println("SwiftBot stop command (simulated).");
    }
}
