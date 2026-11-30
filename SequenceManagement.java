import java.util.ArrayList;
import java.util.Random;

/*
 * SequenceManagement - Simon Swift (Formative Task 2)
 *
 * This class:
 *  - picks random colours
 *  - adds one new colour to the sequence each round
 *  - stores the sequence in an ArrayList
 *  - checks the player's button presses against the sequence
 */
public class SequenceManagement {

    // The four colours used in the game
    String[] colours = {"RED", "GREEN", "BLUE", "YELLOW"};

    // The sequence of colours shown to the player
    ArrayList<String> sequence = new ArrayList<String>();

    // Used to pick random colours
    Random random = new Random();

    // Picks one of the four colours at random
    public String generateRandomColour() {
        int number = random.nextInt(4); // gives 0, 1, 2 or 3
        return colours[number];
    }

    // Adds one new random colour to the end of the sequence
    public void addRandomColour() {
        String newColour = generateRandomColour();
        sequence.add(newColour);
    }

    // Gives the whole sequence (so it can be shown on the LEDs)
    public ArrayList<String> getSequence() {
        return sequence;
    }

    // Gives the colour at a position (0 is the first colour)
    public String getColour(int position) {
        return sequence.get(position);
    }

    // Gives how many colours are in the sequence
    public int getLength() {
        return sequence.size();
    }

    // Checks if the text is one of the four game colours
    public boolean isValidColour(String colour) {
        for (int i = 0; i < colours.length; i++) {
            if (colours[i].equals(colour)) {
                return true;
            }
        }
        return false;
    }

    // Checks one button press
    // Returns true if it is correct, false if it is wrong
    public boolean checkInput(int position, String colour) {
        // Position must be inside the sequence
        if (position < 0 || position >= sequence.size()) {
            return false;
        }
        // Colour must be one of the four colours
        if (isValidColour(colour) == false) {
            return false;
        }
        // Compare with the colour in the sequence
        if (sequence.get(position).equals(colour)) {
            return true;
        } else {
            return false;
        }
    }

    // Empties the sequence for a new game
    public void reset() {
        sequence.clear();
    }

    // Quick test without the SwiftBot
    public static void main(String[] args) {
        SequenceManagement sm = new SequenceManagement();

        // Play 5 rounds and print the sequence each time
        for (int round = 1; round <= 5; round++) {
            sm.addRandomColour();
            System.out.println("Round " + round + ": " + sm.getSequence());
        }

        // The correct colour should pass
        String first = sm.getColour(0);
        System.out.println("Correct colour accepted: " + sm.checkInput(0, first));

        // A wrong colour should fail
        String wrong;
        if (first.equals("RED")) {
            wrong = "GREEN";
        } else {
            wrong = "RED";
        }
        System.out.println("Wrong colour accepted: " + sm.checkInput(0, wrong));

        // Invalid input should fail
        System.out.println("PURPLE accepted: " + sm.checkInput(0, "PURPLE"));
        System.out.println("Position 99 accepted: " + sm.checkInput(99, "RED"));

        // Reset should empty the sequence
        sm.reset();
        System.out.println("Length after reset: " + sm.getLength());
    }
}
