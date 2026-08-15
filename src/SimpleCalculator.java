import java.util.InputMismatchException;
import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double firstNumber = 0;
        double secondNumber = 0;
        while(true) {
            try{
                System.out.print("Enter first number: ");
                 firstNumber = scanner.nextDouble();
                System.out.print("Enter second number: ");
                 secondNumber = scanner.nextDouble();
            }catch(InputMismatchException ex){
                System.out.println("Invalid number. Please try again.");
                scanner.next();
                continue;
            }

            System.out.print("Enter the operator: ");
            char operator = scanner.next().charAt(0);
            double result = 0;
            switch (operator) {
                case '+':

                    result = firstNumber + secondNumber;
                    break;
                case '-':
                    result = firstNumber - secondNumber;
                    break;
                case '*':
                    result = firstNumber * secondNumber;
                    break;
                case '/':
                    if (secondNumber == 0) {
                        System.out.println("Cannot divide by zero");
                        continue;
                    }
                    result = firstNumber / secondNumber;
                    break;
                default:
                    System.out.println("Invalid operator");
                    continue;
            }
            System.out.println("The result is: " + result);
            System.out.print("Play Again? (y/n):");
            String playAgain = scanner.next();
            if(!playAgain.equalsIgnoreCase("y")) {
                break;

            }

        }

        System.out.println("Thanks for playing!");

    }
}
