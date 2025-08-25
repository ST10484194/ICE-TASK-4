import java.util.InputMismatchException;
import java.util.Scanner;

public class ageCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter your age to check voting eligibility: ");
            int age = input.nextInt();

            if (age < 0) {
                
                throw new IllegalArgumentException("Age cannot be negative!");
            }

            
            if (age >= 18) {
                System.out.println(" You are eligible to vote!");
            } else {
                System.out.println(" You are too young to vote.");
            }

        } catch (InputMismatchException e) {
            System.out.println("️Error: Please enter a valid number for age.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}
