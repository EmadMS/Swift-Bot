import java.util.EnumMap;
import java.util.Map;

/**
 * Central mapping between game colours and SwiftBot buttons.
 * Change this mapping only after the group agrees which LED/button
 * pair represents each colour on the physical SwiftBot.
 */
public final class ColourButtonMap {
    private ColourButtonMap() { }

    public static Map<GameColour, GameButton> createDefault() {
        Map<GameColour, GameButton> map =
                new EnumMap<GameColour, GameButton>(GameColour.class);

        map.put(GameColour.RED, GameButton.A);
        map.put(GameColour.GREEN, GameButton.B);
        map.put(GameColour.BLUE, GameButton.X);
        map.put(GameColour.YELLOW, GameButton.Y);

        return map;
    }
}
