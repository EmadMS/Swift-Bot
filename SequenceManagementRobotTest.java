import swiftbot.*;

/*
 * Temporary test for SequenceManagement on the SwiftBot.
 * Plays 3 rounds: blinks the sequence, waits for button presses,
 * and checks each press.
 *
 * Check the SwiftBot method names against DoesMySwiftBotWork.java.
 */
public class SequenceManagementRobotTest {

    // Stores the colour of the last button pressed
    // (volatile makes sure the main loop sees the change from the button)
    static volatile String pressed = "";

    public static void main(String[] args) throws InterruptedException {
        SwiftBotAPI bot = SwiftBotAPI.INSTANCE; // older versions: new SwiftBotAPI()
        SequenceManagement sm = new SequenceManagement();

        // Each button sets the colour it stands for
        bot.enableButton(Button.A, () -> pressed = "RED");
        bot.enableButton(Button.B, () -> pressed = "GREEN");
        bot.enableButton(Button.X, () -> pressed = "BLUE");
        bot.enableButton(Button.Y, () -> pressed = "YELLOW");

        for (int round = 1; round <= 3; round++) {
            sm.addRandomColour();
            System.out.println("Round " + round + ": " + sm.getSequence());

            // Show each colour in the sequence
            for (int i = 0; i < sm.getLength(); i++) {
                blink(bot, sm.getColour(i));
            }

            // Wait for each button press and check it
            for (int i = 0; i < sm.getLength(); i++) {
                pressed = "";
                while (pressed.equals("")) {
                    Thread.sleep(50);
                }

                if (sm.checkInput(i, pressed)) {
                    System.out.println("Press " + (i + 1) + ": " + pressed + " - correct");
                } else {
                    System.out.println("Press " + (i + 1) + ": " + pressed + " - WRONG");
                    System.out.println("Game Over!");
                    bot.disableAllButtons();
                    System.exit(0);
                }
            }
        }

        System.out.println("All 3 rounds passed.");
        bot.disableAllButtons();
        System.exit(0);
    }

    // Lights the FRONT_LEFT LED in a colour for half a second
    static void blink(SwiftBotAPI bot, String colour) throws InterruptedException {
        int[] rgb;
        if (colour.equals("RED")) {
            rgb = new int[] {255, 0, 0};
        } else if (colour.equals("GREEN")) {
            rgb = new int[] {0, 255, 0};
        } else if (colour.equals("BLUE")) {
            rgb = new int[] {0, 0, 255};
        } else {
            rgb = new int[] {255, 255, 0}; // YELLOW
        }

        bot.setUnderlight(Underlight.FRONT_LEFT, rgb);
        Thread.sleep(500);
        bot.disableUnderlights();
        Thread.sleep(300);
    }
}
