import java.util.Scanner;

class GuessGame {

    static final int lower = 0;
    static final int upper = 100;
    static int secret;
    static Scanner scan = new Scanner(System.in);

    public static void setup() {
        secret = (int)(Math.random() * 100);
        System.out.println("I picked a number between 0 and 99.");
    }

    public static int askGuess() {
        System.out.println("Choose a number between 0 and 99:");

        if (scan.hasNextInt()) {
            int guess = scan.nextInt();
            scan.nextLine();
            return guess;
        } else {
            scan.nextLine();
            return -1;
        }
    }

    public static int tryGuess(int guess) {
        if (guess == secret) {
            System.out.println("Got it!");
            return 0;
        } else if (guess < secret) {
            System.out.println("Too low!");
            return -1;
        } else {
            System.out.println("Too high!");
            return 1;
        }
    }

    public static void main(String[] args) {
        setup();

        int guess = askGuess();
        int result = 1;

        if (guess == -1)
            System.out.println("Hey, that's not an int!");
        else
            result = tryGuess(guess);

        if (result != 0) {
            guess = askGuess();
            if (guess == -1)
                System.out.println("Hey, that's not an int!");
            else
                result = tryGuess(guess);
        }

        if (result != 0) {
            guess = askGuess();
            if (guess == -1)
                System.out.println("Hey, that's not an int!");
            else
                result = tryGuess(guess);
        }

        scan.close();
    }
}