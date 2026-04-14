import java.util.Scanner;
import java.util.Random;

public class Index{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int randomNumber;
        int guess;
        int attempts = 0;
        System.out.println();
        System.out.println("Number Guessing Game");
        System.out.println();
        randomNumber = random.nextInt(1 ,101);

        do {
            System.out.print("Guess the number between 1 to 100: ");
            guess = scanner.nextInt();
            if (guess > randomNumber) {
                System.out.println("Too High!");
                attempts++;
            } else if (guess < randomNumber) {
                System.out.println("Too Low!");
                attempts++;
            } else {
                System.out.println("You guessed it!");
                attempts++;
            }
        }while(guess != randomNumber);
        System.out.println(attempts +" attempts taken.");
        scanner.close();

    }
}
