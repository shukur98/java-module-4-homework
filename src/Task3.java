import java.util.Scanner;

public class Task3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Ilkin balansi daxil edin: ");
        double balance = input.nextDouble();

        System.out.print("Emeliyyat meblegini daxil edin (dayanmaq ucun 0): ");
        double amount = input.nextDouble();

        while (amount != 0) {

            balance = balance + amount;

            System.out.println("Cari balans: " + balance);

            if (balance < 0) {
                System.out.println("Xeberdarliq: Balans menfidir!");
            }

            System.out.print("Emeliyyat meblegini daxil edin (dayanmaq ucun 0): ");
            amount = input.nextDouble();
        }

        System.out.println("Son balans: " + balance);
    }
}