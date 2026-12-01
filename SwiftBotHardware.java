import swiftbot.*;

// Neel - SwiftBotHardware
// Controls the LEDs, buttons and wheels

public class SwiftBotHardware {
    SwiftBotAPI bot;

    // The colour of the last button pressed ("" means none yet).
    //
    // Why "volatile"? The buttons are handled by the SwiftBot in the
    // background, separately from our main program. Without "volatile",
    // Java is allowed to keep its own copy of this variable inside the
    // while loop in readButton(), and might never notice a button was
    // pressed. "volatile" tells Java to always check the latest value.
    volatile String pressed = "";

    public SwiftBotHardware() {
        bot = SwiftBotAPI.INSTANCE;

        // Pair each button with a colour
        bot.enableButton(Button.A, () -> pressed = "RED");
        bot.enableButton(Button.B, () -> pressed = "GREEN");
        bot.enableButton(Button.X, () -> pressed = "BLUE");
        bot.enableButton(Button.Y, () -> pressed = "YELLOW");
    }

    // Gives the RGB values for a colour
    public int[] getRGB(String colour) {
        if (colour.equals("RED")) {
            return new int[] {255, 0, 0};
        } else if (colour.equals("GREEN")) {
            return new int[] {0, 255, 0};
        } else if (colour.equals("BLUE")) {
            return new int[] {0, 0, 255};
        } else {
            return new int[] {255, 255, 0}; // YELLOW
        }
    }

    // Gives the LED paired with a colour
    public Underlight getLED(String colour) {
        if (colour.equals("RED")) {
            return Underlight.FRONT_LEFT;
        } else if (colour.equals("GREEN")) {
            return Underlight.FRONT_RIGHT;
        } else if (colour.equals("BLUE")) {
            return Underlight.BACK_LEFT;
        } else {
            return Underlight.BACK_RIGHT; // YELLOW
        }
    }

    // Blinks the LED for one colour
    public void displayColour(String colour) {
        bot.setUnderlight(getLED(colour), getRGB(colour));
        wait(700);
        bot.disableUnderlights();
        wait(300);
    }

    // Waits for a button press and returns its colour
    public String readButton() {
        pressed = "";
        while (pressed.equals("")) {
            wait(20);
        }
        String colour = pressed;

        // Light the paired LED so the player sees their press
        bot.setUnderlight(getLED(colour), getRGB(colour));
        wait(300);
        bot.disableUnderlights();

        pressed = ""; // ignore any extra presses during the flash
        System.out.println("You pressed " + colour);
        return colour;
    }

    // Turns all 4 game LEDs on in one colour
    public void allLEDsOn(String colour) {
        bot.setUnderlight(Underlight.FRONT_LEFT, getRGB(colour));
        bot.setUnderlight(Underlight.FRONT_RIGHT, getRGB(colour));
        bot.setUnderlight(Underlight.BACK_LEFT, getRGB(colour));
        bot.setUnderlight(Underlight.BACK_RIGHT, getRGB(colour));
    }

    public void ledsOff() {
        bot.disableUnderlights();
    }

    // Moves the wheels. Speed is from -100 to 100.
    public void move(int leftSpeed, int rightSpeed, int time) {
        bot.move(leftSpeed, rightSpeed, time);
    }

    public void stopWheels() {
        bot.stopMove();
    }

    // Pauses the program for a number of milliseconds
    public void wait(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            // ignore
        }
    }

    // Tests every LED and button
    public void testHardware() {
        String[] colours = {"RED", "GREEN", "BLUE", "YELLOW"};

        System.out.println("LED test: each LED should light up in its colour.");
        for (int i = 0; i < colours.length; i++) {
            System.out.println(colours[i] + " on " + getLED(colours[i]));
            displayColour(colours[i]);
        }

        System.out.println("Button test: press A, B, X and Y.");
        boolean red = false, green = false, blue = false, yellow = false;
        while (!(red && green && blue && yellow)) {
            String colour = readButton();
            if (colour.equals("RED")) red = true;
            if (colour.equals("GREEN")) green = true;
            if (colour.equals("BLUE")) blue = true;
            if (colour.equals("YELLOW")) yellow = true;
        }
        System.out.println("All buttons and LEDs work!");
    }

    // Stops the wheels and turns everything off
    public void stop() {
        try {
            bot.stopMove();
            bot.disableUnderlights();
            bot.disableAllButtons();
        } catch (Exception e) {
            // already stopped
        }
    }
}
