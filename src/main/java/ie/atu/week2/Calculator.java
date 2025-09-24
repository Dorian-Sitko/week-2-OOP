package ie.atu.week2;
import java.util.Scanner;
public class Calculator {
    public static void main (String[] args) {
        Scanner scan1 = new Scanner((System.in));
        //Prompt the user for a number
        System.out.println("Please enter a number: ");
        double firstNum = scan1.nextDouble();
        System.out.println("You entered "+firstNum);
        //Prompt the user for a second number
        System.out.println("Please enter a second number: ");
        double secondNum = scan1.nextDouble();
        System.out.println("You entered "+secondNum);
        //Display the total on the screen
        System.out.println("Pick a operation, add, subtract, multiply or divide");
        String operation = scan1.next();
        System.out.println("You entered "+operation);
        double result = switch (operation)  {
            case "add" -> {
                yield   firstNum + secondNum;

            }
            case "subtract" -> {
                yield firstNum - secondNum;
            }
            case "multiply" -> {
                yield firstNum * secondNum;
            }
            case "divide" -> {
                yield firstNum / secondNum;
            }
            default -> {
                System.out.println("Invalid operation.");
                yield 0;
            }
        };
        System.out.println("The sum is "+result);
    }
}i
