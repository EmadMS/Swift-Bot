/**
 * Hardware abstraction used by the game.
 * The included console implementation makes the project runnable on a
 * computer. Replace it with a SwiftBot API implementation after checking
 * Brunel's DoesMySwiftBotWork.java template and installed API version.
 */
public interface SwiftBotHardware {
    void displayColour(GameColour colour);
    GameButton readButton();
    void blinkGameColoursRandomly();
    void moveVArm(int distanceCm, int speed, int turnDegrees);
    void stop();
}
