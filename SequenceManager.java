import java.util.ArrayList;
import java.util.Random;

// Faris - SequenceManager
// Makes the random sequence and checks the player's presses

public class SequenceManager {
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
