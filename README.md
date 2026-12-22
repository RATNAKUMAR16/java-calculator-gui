# Java Calculator GUI

A minimal Swing calculator UI backed by a separately testable arithmetic core.

## Objective
Practice Swing event handling while keeping arithmetic logic independent of the UI.

## Technologies Used
Java 17+, Swing.

## Requirements
JDK 17+ and a graphical desktop session for the UI.

## Working Principle
Two finite operands and one of `+`, `-`, `*`, `/` are evaluated; division by zero is rejected.

## Implementation
`src/Calculator.java` contains pure operations; `src/CalculatorApp.java` provides text fields and a result label.

## Execution Instructions
Compile `javac -d out src/*.java tests/SmokeTest.java`; test `java -ea -cp out SmokeTest`; launch `java -cp out CalculatorApp` in a GUI session.

## Circuit Diagram
Not applicable: desktop software.

## Results and Output
The result depends on values entered. The GUI was not screenshot-tested in this headless environment.

## Applications
Desktop GUI and event-driven programming practice.

## Future Improvements
Add keyboard controls, expression history, and accessibility review.
