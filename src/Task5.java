import java.util.Scanner;

public class Task5 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Ilkin emanet meblegini daxil edin: ");
        double initialAmount = input.nextDouble();

        System.out.print("Illik faiz derecesini daxil edin: ");
        double interestRate = input.nextDouble();

        double amount = initialAmount;
        double targetAmount = initialAmount * 2;
        int year = 0;

        if (interestRate <= 0) {
            System.out.println("Faiz derecesi 0-dan boyuk olmalidir.");
        } else {

            while (amount < targetAmount) {

                amount = amount + amount * interestRate / 100;
                year++;

                System.out.println(year + "-ci il: " + amount);
            }

            System.out.println("Emanetin ikiqat artmasi ucun " + year + " il lazimdir.");
        }
    }
}