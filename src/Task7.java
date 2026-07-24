import java.util.Scanner;

public class Task7 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int secretNumber = 42;
        int guess = 0;
        int attempts = 0;

        while (guess != secretNumber) {

            System.out.print("Ededi texmin edin: ");
            guess = input.nextInt();

            attempts++;

            if (guess < secretNumber) {
                System.out.println("Boyukdur");
            } else if (guess > secretNumber) {
                System.out.println("Kicikdir");
            } else {
                System.out.println("Tapdin!");
            }
        }

        System.out.println("Cehdlerin sayi: " + attempts);
    }
}