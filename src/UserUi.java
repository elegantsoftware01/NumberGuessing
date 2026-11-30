import java.util.Scanner;

public class UserUi {

    Scanner scanner = new Scanner(System.in);

    void welcomeMessage(){
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
    }

    void displayMessage(String message){
        System.out.println(message);
    }

    int askDifficulty() {
        while (true){
            System.out.println("\nPlease select the difficulty level:");
            System.out.println("1. Easy (10 chances)");
            System.out.println("2. Medium (5 chances)");
            System.out.println("3. Hard (3 chances)");
            System.out.print("Pick one: ");
            String input = scanner.next();

            if (isValidInteger(input)) {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 3) {
                    return choice;
                }
            }
            System.out.println("Invalid choice!");
        }
    }

    int askGuess(){
        while (true){
            System.out.print("Enter your guess (1-100): ");
            String input = scanner.next();

            if (isValidInteger(input)) {
                int guess = Integer.parseInt(input);
                if (guess >= 1 && guess <= 100) {
                    return guess;
                }
            }
            System.out.print("Try again, (1-100)");
        }

    }

    boolean playAgain(){
        System.out.print("Do you want to play again? (Y/N): ");
        String input = scanner.next().trim().toUpperCase();

        return input.equals("Y");
    }

    boolean isValidInteger(String input){
        try {
            Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
