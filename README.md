# Simple Calculator

A console-based Java calculator that performs basic arithmetic operations with input validation and error handling.

## Features
- Supports addition, subtraction, multiplication, and division
- Handles divide-by-zero gracefully
- Validates numeric input (won't crash on invalid entries like letters)
- Validates operator input (rejects unsupported operators)
- Repeats calculations in a loop until the user chooses to stop

## How to run
1. Clone the repo
2. Open in IntelliJ
3. Run `SimpleCalculator.java` inside `src`

## Example
Enter first number: 10
Enter second number: 4
Enter the operator: /
The result is: 2.5
Play Again? (y/n): n
Thanks for playing!

## Concepts practiced
- `Scanner` for user input
- `switch` statements
- Exception handling (`try-catch` with `InputMismatchException`)
- `while(true)` loop with explicit `break` for controlled looping
- Input validation and error handling
- Git version control workflow