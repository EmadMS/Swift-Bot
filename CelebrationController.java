/** Handles the required celebration when the score is at least five. */
public class CelebrationController {
    private final SwiftBotHardware hardware;

    public CelebrationController(SwiftBotHardware hardware) {
        this.hardware = hardware;
    }

    public int calculateSpeed(int score) {
        if (score < 5) return 40;
        if (score >= 10) return 100;
        return score * 10;
    }

    public void performCelebration(int score) {
        if (score < 5) {
            return;
        }

        int speed = calculateSpeed(score);

        System.out.println("Celebration dive! Score: " + score
                + ", calculated speed: " + speed);

        // Required random colour blinks before movement.
        hardware.blinkGameColoursRandomly();

        // Each arm is 30 cm. The turn angle and actual calibration
        // must be verified on the physical SwiftBot.
        hardware.moveVArm(30, speed, -60);
        hardware.moveVArm(30, speed, 120);

        // Required random colour blinks after movement.
        hardware.blinkGameColoursRandomly();
    }
}
