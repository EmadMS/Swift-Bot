import swiftbot.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class CelebrationController {

    // calibration results from my tests, change these if the bot is recalibrated
    static double cmPerSecondPerSpeed = 0.30;
    static double msPerDegree = 6.0;

    static int[] red = {255, 0, 0};
    static int[] green = {0, 255, 0};
    static int[] blue = {0, 0, 255};
    static int[] yellow = {255, 255, 0};

    public static void main(String[] args) {
        try {
            SwiftBotAPI swiftBot = new SwiftBotAPI();
            Scanner input = new Scanner(System.in);

            System.out.print("Enter a test score: ");
            int score = input.nextInt();

            celebrate(swiftBot, score);
        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }

    public static void celebrate(SwiftBotAPI swiftBot, int score) {
        int speed;

        if (score >= 5) {

            if (score >= 10) {
                speed = 100;
            } else {
                speed = score * 10;
            }

            blinkRandomOrder(swiftBot);

            // time to travel 30 cm using the calibration results
            double cmPerSecond = speed * cmPerSecondPerSpeed;
            double seconds = 30 / cmPerSecond;
            int armTime = (int) (seconds * 1000);

            // the arms of the V are 60 degrees apart so the bot turns 120
            int turnTime = (int) (120 * msPerDegree);

            try {
                swiftBot.move(speed, speed, armTime);
                swiftBot.move(50, -50, turnTime);
                swiftBot.move(speed, speed, armTime);
                swiftBot.stopMove();
            } catch (Exception e) {
                System.out.println("Problem moving the SwiftBot: " + e.getMessage());
            }

            blinkRandomOrder(swiftBot);

        } else {
            speed = 40;
        }
    }

    // blinks each colour once, shuffling the numbers 0-3 to get a random order
    public static void blinkRandomOrder(SwiftBotAPI swiftBot) {
        ArrayList<Integer> order = new ArrayList<Integer>();
        order.add(0);
        order.add(1);
        order.add(2);
        order.add(3);

        Collections.shuffle(order);

        for (int i = 0; i < order.size(); i++) {
            int[] colour;

            if (order.get(i) == 0) {
                colour = red;
            } else if (order.get(i) == 1) {
                colour = green;
            } else if (order.get(i) == 2) {
                colour = blue;
            } else {
                colour = yellow;
            }

            try {
                swiftBot.fillUnderlights(colour);
                Thread.sleep(500);
                swiftBot.disableUnderlights();
                Thread.sleep(200);
            } catch (Exception e) {
                System.out.println("Problem blinking the LEDs: " + e.getMessage());
            }
        }
    }
}
