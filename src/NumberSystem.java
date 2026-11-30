import java.util.Random;

public class NumberSystem {

    private final Random random;

    NumberSystem(){
        this.random = new Random();
    }

    public int generateNum(){
        return random.nextInt(1,101);
    }

    String hint(int targetNum, int lastGuess){
        int difference = targetNum - lastGuess;

        if (targetNum <= 10){
            return "Hint  : You are very close ! (within 10)";
        }
        if (difference % 2 == 0){
            return "The number is even";
        }else {
            return "The number is odd";
        }
    }
}
