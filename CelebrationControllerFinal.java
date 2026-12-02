import java.util.ArrayList;
import java.util.Random;

// Emad - CelebrationController
// V-shaped dive when the score is 5 or more

public class CelebrationController {
    SwiftBotHardware hardware;
    Random random = new Random();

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

        // Take colours out at random order until none are left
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
                                                  // The movement is designed according to the flowchart and the brief provided
    }
}
