import java.util.Scanner;
import java.util.Random;

public class GuessThePassword {
    public static void main (String[] diarrhea) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int password = random.nextInt(10000);

        int guesses = 0;

        boolean correct = false;

        System.out.println("Enter a number between 1 and 9999 to guess the password --->");

        while (correct == false) {

            int number = scanner.nextInt();

            guesses += 1;

            if (number == password) {
                System.out.println("Great job, you got it!");
                correct = true;
            } else if (number - password <= 20 && number - password >= -20) {
                System.out.println("So close!");
            } else if (number - password <= 100 && number - password >= -100) {
                System.out.println("Getting warm!");
            } else if (number - password <= 200 && number - password >= -200) {
                System.out.println("Getting a bit close!");
            } else if (number % password == 0) {
            System.out.println("Your number is a multiple of this number." );
        }

        if (number > password) {
                System.out.println("Number of guesses: "+guesses+" \nToo big, try guessing a little lower --->" );
            }

            if (number < password) {
                System.out.println("Number of guesses: "+guesses+" \nToo small, try guessing a little higher --->" );
            }



        }

    }
}



