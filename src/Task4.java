import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int maxGoals = 0;
        int bestPlayer = 1;

        for (int i = 1; i <= 5; i++) {

            System.out.print(i + "-ci oyuncunun qol sayini daxil edin: ");
            int goals = input.nextInt();

            if (i == 1 || goals > maxGoals) {
                maxGoals = goals;
                bestPlayer = i;
            }
        }

        System.out.println("En yaxsi oyuncu: " + bestPlayer);
        System.out.println("Qol sayi: " + maxGoals);
    }
}