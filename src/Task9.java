import java.util.Scanner;

public class Task9 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice = -1;

        while (choice != 0) {

            System.out.println("1) Cem");
            System.out.println("2) Ferq");
            System.out.println("3) Hasil");
            System.out.println("4) Bolme");
            System.out.println("0) Cixis");

            System.out.print("Seciminizi daxil edin: ");
            choice = input.nextInt();

            if (choice >= 1 && choice <= 4) {

                System.out.print("Birinci ededi daxil edin: ");
                double number1 = input.nextDouble();

                System.out.print("Ikinci ededi daxil edin: ");
                double number2 = input.nextDouble();

                if (choice == 1) {
                    System.out.println("Netice: " + (number1 + number2));
                } else if (choice == 2) {
                    System.out.println("Netice: " + (number1 - number2));
                } else if (choice == 3) {
                    System.out.println("Netice: " + (number1 * number2));
                } else if (choice == 4) {

                    if (number2 == 0) {
                        System.out.println("0-a bolmek olmaz.");
                    } else {
                        System.out.println("Netice: " + (number1 / number2));
                    }
                }

            } else if (choice == 0) {
                System.out.println("Proqram dayandirildi.");
            } else {
                System.out.println("Yanlis secim.");
            }

            System.out.println();
        }
    }
}