import java.util.*;

public class BullsAndCows {
    private static final int CODE_LENGTH = 4;
    private String secretCode;
    private int attempts;
    private Scanner scanner;

    public BullsAndCows() {
        scanner = new Scanner(System.in);
        attempts = 0;
    }

    // Generate a random 4-digit code with unique digits
    private void generateSecretCode() {
        List<Integer> digits = new ArrayList<>();
        for (int i = 0; i <= 9; i++) {
            digits.add(i);
        }
        Collections.shuffle(digits);

        StringBuilder code = new StringBuilder();
        for (int i = 0; i < CODE_LENGTH; i++) {
            code.append(digits.get(i));
        }
        secretCode = code.toString();
    }

    // Validate user input
    private boolean isValidGuess(String guess) {
        if (guess.length() != CODE_LENGTH) {
            System.out.println("Error: Please enter exactly " + CODE_LENGTH + " digits.");
            return false;
        }

        if (!guess.matches("\\d+")) {
            System.out.println("Error: Please enter only digits (0-9).");
            return false;
        }

        // Check for duplicate digits
        Set<Character> uniqueDigits = new HashSet<>();
        for (char c : guess.toCharArray()) {
            if (!uniqueDigits.add(c)) {
                System.out.println("Error: Digits must be unique.");
                return false;
            }
        }

        return true;
    }

    // Calculate bulls and cows
    private int[] calculateBullsAndCows(String guess) {
        int bulls = 0;
        int cows = 0;

        for (int i = 0; i < CODE_LENGTH; i++) {
            char guessChar = guess.charAt(i);

            if (guessChar == secretCode.charAt(i)) {
                bulls++;
            } else if (secretCode.indexOf(guessChar) != -1) {
                cows++;
            }
        }

        return new int[]{bulls, cows};
    }

    // Main game loop
    public void play() {
        generateSecretCode();

        System.out.println("I've generated a " + CODE_LENGTH + "-digit code with unique digits.");
        System.out.println("Try to guess it!");
        System.out.println("\nRules:");
        System.out.println("- Bulls: Correct digit in correct position");
        System.out.println("- Cows: Correct digit in wrong position");
        System.out.println("- Type 'giveup' to reveal the code and end the game");

        boolean won = false;
        boolean gaveUp = false;

        while (!won && !gaveUp) {
            System.out.print("Enter your guess (" + CODE_LENGTH + " unique digits) or 'giveup': ");
            String input = scanner.nextLine().trim();

            // Check if user wants to give up
            if (input.equalsIgnoreCase("giveup")) {
                gaveUp = true;

                System.out.println("You gave up!");
                System.out.println("The secret code was: " + secretCode);
                System.out.println("You made " + attempts + " attempts before giving up.But You Almost There!");

                break;
            }

            if (!isValidGuess(input)) {
                continue;
            }

            attempts++;
            int[] result = calculateBullsAndCows(input);
            int bulls = result[0];
            int cows = result[1];

            System.out.println("Result: " + bulls + " Bulls, " + cows + " Cows");

            if (bulls == CODE_LENGTH) {
                won = true;

                System.out.println(" Congratulations! You won! ");
                System.out.println("You guessed the code in " + attempts + " attempts!");
                System.out.println("The secret code was: " + secretCode);

            } else {
                System.out.println("Attempts so far: " + attempts + "\n");
            }
        }

        playAgain();
    }

    // Ask if player wants to play again
    private void playAgain() {
        System.out.print("\nWould you like to play again? (yes/no): ");
        String response = scanner.nextLine().trim().toLowerCase();

        if (response.equals("yes") || response.equals("y")) {
            attempts = 0;
            System.out.println("\n");
            play();
        } else {
            System.out.println("Thanks for playing! Goodbye!");
            scanner.close();
        }
    }

    public static void main(String[] args) {
        BullsAndCows game = new BullsAndCows();
        game.play();
    }
}