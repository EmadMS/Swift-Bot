SimonSwift — Eclipse Java project
==================================

RUN ON A COMPUTER (DESKTOP SIMULATION)
1. Import this folder into Eclipse as an existing project.
2. Ensure a compatible JDK is selected (Java 8+ recommended).
3. Open src/SimonSwift.java.
4. Right-click -> Run As -> Java Application.
5. Enter A, B, X or Y to simulate SwiftBot button presses.
6. At each successfully completed 5th round, enter Y or N.

PROJECT STRUCTURE
All Java files are in src and the default package, as required by
the assignment brief.

IMPORTANT HARDWARE LIMITATION
This project runs the game in a console simulator. It does not control
the physical SwiftBot. The physical API implementation is intentionally
not guessed because SwiftBot API versions and Brunel's template matter.

To connect the physical robot:
- Obtain Brunel's DoesMySwiftBotWork.java and the approved SwiftBot API.
- Create a class that implements SwiftBotHardware.
- Implement displayColour, readButton, blinkGameColoursRandomly,
  moveVArm and stop using the exact API calls in the lab template.
- Update SimonSwift.java to instantiate that adapter instead of
  ConsoleSwiftBotSimulator.
- Calibrate movement to achieve each 30 cm arm. Do not assume the
  speed/time relationship without testing the physical robot.

ASSIGNMENT REQUIREMENTS COVERED
- Random colour sequence that grows by one each round
- Four colours and four button inputs
- Score increments after a fully correct round
- Round and score displayed at the start of each round
- Quit/continue prompt after successful rounds 5, 10, 15, ...
- Required game-over and quit messages
- Final score and last round
- Celebration at score >= 5, random colour blinks before/after
- Speed calculation: below 5 -> 40; 5-9 -> score*10; 10+ -> 100
- Two 30 cm V arms (hardware movement requires calibration)

Before submission, the group must test on University computers and
physical SwiftBot, review the code, and document actual contributions
and generative AI use according to the brief.
