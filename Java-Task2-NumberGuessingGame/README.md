# 🎯 Number Guessing Game

## Project Overview
The Number Guessing Game is a Java-based console application developed as part of the OASIS INFOBYTE Java Development Internship.

It allows users to guess a randomly generated number within a limited number of attempts. The game provides hints, tracks attempts, and offers different difficulty levels.

## Features
- **Random Number Generation:** Generates a random number for each round.
- **Difficulty Levels:** Choose between Easy, Medium, and Hard.
- **Guessing Hints:** Displays "Too High!" or "Too Low!" based on the guess.
- **Attempt Counter:** Tracks the number of attempts used and remaining.
- **Win/Loss Message:** Displays the result of each round.
- **Play Again:** Allows users to start another round.
- **Round Summary:** Displays rounds played and total wins.

## Technologies Used
- Java
- Java Random Class
- Java Scanner Class
- VS Code

## Difficulty Levels

| Level | Number Range | Maximum Attempts |
|---|---|---|
| Easy | 1–50 | 10 |
| Medium | 1–100 | 7 |
| Hard | 1–200 | 5 |

## How to Run the Project

1. Install Java JDK.
2. Open the project folder in VS Code.
3. Open the terminal.
4. Compile the project:

   `javac -d out src/NumberGuessingGame.java`

5. Run the application:

   `java -cp out NumberGuessingGame`

## Project Structure

```text
Java-Task2-NumberGuessingGame/
├── src/
│   └── NumberGuessingGame.java
├── out/
└── README.md
```

## Internship Details
- **Organization:** OASIS INFOBYTE
- **Track:** Java Development
- **Task:** Task 2 – Number Guessing Game

## Developed By
Java Development Intern