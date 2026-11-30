// Lets me use ArrayList (a list that can grow) without writing java.util.ArrayList
	import java.util.ArrayList;
	// Lets me use Random to generate random numbers for picking colours
	import java.util.Random;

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
	}
