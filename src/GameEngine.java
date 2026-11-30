public class GameEngine {

    private final UserUi userUi;
    private Levels dificultyLevels;
    private final NumberSystem numberSystem;
    private int targetNumber;

    public GameEngine() {
        this.userUi = new UserUi();
        this.numberSystem = new NumberSystem();
    }

    public void startGame(){
        userUi.welcomeMessage();
        boolean playAgain;

        do {
            setUpGame();
            playGame();
            playAgain = userUi.playAgain();
        }while (playAgain);

    }

    public void setUpGame(){
        int choice = userUi.askDifficulty();
        dificultyLevels = Levels.Choices(choice);

        System.out.println("Great! You have selected the " + dificultyLevels.name() + " difficulty level.");
        System.out.println("Let's start the game!");
        targetNumber = numberSystem.generateNum();
    }

    public void playGame() {
        int attempts = 0;
        boolean guessCorrectly = false;

        while (attempts < dificultyLevels.getMaxAttempts()) {
            int guess = userUi.askGuess();
            attempts++;

            if (guess == targetNumber) {
                userUi.displayMessage("Congratulations! You guessed the correct number in " + attempts + " attempts");
                guessCorrectly = true;
                break;
            } else if (guess < targetNumber) {
                userUi.displayMessage("Incorrect! The number is greater than " + guess);
            } else {
                userUi.displayMessage("Incorrect! The number is less than " + guess);
            }

            if (attempts % 2 == 0){
                userUi.displayMessage(numberSystem.hint(targetNumber, guess));
            }
        }

        if (!guessCorrectly) {
            System.out.println("---Game Over---");
            System.out.println("You loose");
        }

    }
}
