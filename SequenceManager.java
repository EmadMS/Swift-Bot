import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/** Stores the growing Simon sequence and checks button input. */
public class SequenceManager {
    private final List<GameColour> sequence = new ArrayList<GameColour>();
    private final Map<GameColour, GameButton> colourToButton;
    private final Random random = new Random();

    public SequenceManager(Map<GameColour, GameButton> mapping) {
        if (mapping == null || mapping.size() != GameColour.values().length) {
            throw new IllegalArgumentException("A complete four-colour mapping is required.");
        }

        colourToButton = new EnumMap<GameColour, GameButton>(GameColour.class);
        colourToButton.putAll(mapping);

        for (GameColour colour : GameColour.values()) {
            if (colourToButton.get(colour) == null) {
                throw new IllegalArgumentException("Missing button mapping for " + colour);
            }
        }

        if (colourToButton.size() != GameButton.values().length
                || !new java.util.HashSet<GameButton>(colourToButton.values())
                        .containsAll(java.util.Arrays.asList(GameButton.values()))) {
            throw new IllegalArgumentException("Each button must be paired with exactly one colour.");
        }
    }

    /** Add exactly one new random colour to the existing sequence. */
    public void addRandomColour() {
        GameColour[] colours = GameColour.values();
        sequence.add(colours[random.nextInt(colours.length)]);
    }

    public List<GameColour> getSequence() {
        return Collections.unmodifiableList(new ArrayList<GameColour>(sequence));
    }

    public int getSequenceLength() {
        return sequence.size();
    }

    public boolean isCorrectAt(int index, GameButton pressedButton) {
        if (index < 0 || index >= sequence.size()) {
            throw new IndexOutOfBoundsException("Sequence index is out of range.");
        }
        if (pressedButton == null) {
            return false;
        }
        GameButton expected = colourToButton.get(sequence.get(index));
        return expected == pressedButton;
    }

    public void reset() {
        sequence.clear();
    }
}
