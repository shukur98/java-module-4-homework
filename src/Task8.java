import java.util.Scanner;

public class Task8 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Yasi daxil edin: ");
        int age = input.nextInt();

        double ticketPrice;

        if (age <= 7) {
            ticketPrice = 0;
        } else if (age <= 17) {
            ticketPrice = 3;
        } else if (age <= 64) {
            ticketPrice = 7;
        } else {
            ticketPrice = 4;
        }

        System.out.print("Bilet sayini daxil edin: ");
        int ticketCount = input.nextInt();

        double totalPrice = ticketPrice * ticketCount;

        System.out.println("Bir biletin qiymeti: " + ticketPrice + " AZN");
        System.out.println("Umumi mebleg: " + totalPrice + " AZN");
    }
}