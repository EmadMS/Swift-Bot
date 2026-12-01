# 🤖🎮 Simon Swift
**Watch the Lights. Beat the Sequence.**

Simon Swift is an interactive memory game built in Java for the **SwiftBot** robot (Formative Task 2). Players watch a growing sequence of coloured underlight flashes and repeat it using the SwiftBot's physical buttons—complete with a built-in hardware test and an autonomous V-shaped celebration dive when you hit a score of 5 or more.

[Report Bug](https://github.com/EmadMS/Swift-Bot/issues) · [Request Feature](https://github.com/EmadMS/Swift-Bot/issues)

---

## 🚀 Features

### 🌈 Interactive Gameplay
- **Growing Colour Sequences:** Adds one new random colour (`RED`, `GREEN`, `BLUE`, or `YELLOW`) at the end of every round.
- **Real-Time Button Feedback:** Pressing a physical SwiftBot button lights up its paired underlight LED so you immediately see your input.
- **Milestone Prompts:** Every 5th round (`round % 5 == 0`), the game asks whether you want to continue or finish with `"See you again champ!"`.
- **Built-In Hardware Test:** Optional startup check (`testHardware`) verifies every underlight LED and all four buttons (`A`, `B`, `X`, `Y`) before playing.

### 🎉 Celebration Dive (`score >= 5`)
- **Random Light Show:** Flashes all four underlights in a randomized colour order before and after driving.
- **Dynamic Speed Scaling:** Scales wheel speed based on your final score.
- **Autonomous V-Shaped Dive:** Drives a 30 cm arm, pivots at the bottom of the V, and drives the second 30 cm arm—with a `finally` safety stop so the wheels always halt cleanly.

---

## 🎮 Hardware Mapping

| Colour | RGB Value | Underlight LED | SwiftBot Button |
| :--- | :--- | :--- | :--- |
| 🔴 **RED** | `(255, 0, 0)` | `FRONT_LEFT` | **A** |
| 🟢 **GREEN** | `(0, 255, 0)` | `FRONT_RIGHT` | **B** |
| 🔵 **BLUE** | `(0, 0, 255)` | `BACK_LEFT` | **X** |
| 🟡 **YELLOW** | `(255, 255, 0)` | `BACK_RIGHT` | **Y** |

---

## 🛠️ Architecture & Tech Stack

Built with **Java** and the **SwiftBot API (`SwiftBot-API-6.0.0.jar`)**, organized into six focused classes:

| File | Owner | Role & Description |
| :--- | :--- | :--- |
| `SimonSwift.java` | Team | Entry point (`main`), optional hardware test prompt, wires components, and starts the game. |
| `GameController.java` | Junaid | Manages rounds, score tracking, LED sequence playback, button verification, and end-of-game flow. |
| `SequenceManager.java` | Faris | Generates random colours, extends the `ArrayList` sequence, and checks player inputs. |
| `SwiftBotHardware.java` | Neel | Interfaces with `SwiftBotAPI.INSTANCE` for LEDs, `volatile`-backed button listeners, wheels, and hardware tests. |
| `CelebrationController.java` | Emad | Runs randomized LED blinks, score-based speed calculation, and the V-shaped celebration dive. |
| `ConsoleUI.java` | Sayed | Handles terminal banners, round/score display, final results, and validated `y`/`n` prompts. |

---

## ⚙️ Celebration Mechanics

When the game ends with `score >= 5`, `CelebrationController` computes the wheel speed and arm duration:

| Score Range | Wheel Speed |
| :--- | :--- |
| `< 5` | `40` |
| `5 – 9` | `score * 10` |
| `10+` | `100` |

Arm drive time scales inversely with speed (`armTime = timeFor30cmAt100 * 100 / speed`). Default calibration values in `CelebrationController.java`:
- `timeFor30cmAt100 = 750` ms
- `turnTime = 900` ms

---

## 🧪 Quick Start Guide

Follow these steps to compile and run Simon Swift on your SwiftBot.

### 1. Prerequisites
- Java Development Kit (JDK) installed on the SwiftBot
- `SwiftBot-API-6.0.0.jar` in the working directory

### 2. Clone & Checkout Branch
```bash
git clone -b Testing https://github.com/EmadMS/Swift-Bot.git
cd Swift-Bot
```

### 3. Compile
```bash
javac -cp SwiftBot-API-6.0.0.jar *.java
```

### 4. Run
```bash
java -cp SwiftBot-API-6.0.0.jar:. SimonSwift
```

> **Calibration Tip:** Before running on a new surface, test `CelebrationController.java` on your physical SwiftBot and adjust `timeFor30cmAt100` and `turnTime` if needed to match a 30 cm V-dive.

---

## 🔮 Future Roadmap
- **Persistent High Scores:** Save top scores locally across sessions.
- **Difficulty Modes:** Speed up LED blink timings on higher rounds.
- **Input Timeout:** Add a per-press timer so players must respond within a set window.
- **Replay Loop:** Allow starting a new game directly without relaunching the program.

---

**Watch the Lights. Beat the Sequence.**  
Created by **EmadMS, Sayed, Faris, Junaid & Neel**
