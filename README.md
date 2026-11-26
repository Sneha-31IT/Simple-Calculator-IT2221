# Simple Calculator

A basic desktop calculator built with Java Swing. It provides a graphical interface for addition, subtraction, multiplication, and division.

## Features

- Addition
- Subtraction
- Multiplication
- Division
- Clear/reset button
- Calculation history display
- Division-by-zero error handling

## Requirements

- Java Development Kit (JDK) 8 or newer
- A desktop environment that supports Java Swing

## How to Run

Open a terminal in the project directory and compile the Java source:

```powershell
javac SimpleCalculator.java
```

Then start the application:

```powershell
java SimpleCalculator
```

The calculator window will open on screen.

## Using the Calculator

1. Enter the first number by selecting the number buttons.
2. Select an operator: `+`, `-`, `*`, or `/`.
3. Enter the second number.
4. Select `=` to display the result.
5. Select `C` to clear the display and reset the calculation.

The top label shows the current calculation, while the text field shows the entered value or result.

## Division by Zero

Dividing by zero displays `Cannot divide by zero` in the history label and `Error` in the result field. Select `C` to reset the calculator.
