public enum Levels {

    EASY(10),
    MEDIUM(5),
    HARD(3);

    private final int maxAttempts;

    Levels(int maxAttempts){
        this.maxAttempts = maxAttempts;
    }
    public int getMaxAttempts(){
        return maxAttempts;
    }
    public static Levels Choices(int choice){
        return switch (choice){
            case 1 -> EASY;
            case 2 -> MEDIUM;
            case 3 -> HARD;
            default -> throw new IllegalStateException("Invalid value: " + choice + "Values should be 1,2 or 3");
        };

    }
}
