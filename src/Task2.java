import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int sum = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print(i + "-ci telebenin balini daxil edin: ");
            int score = input.nextInt();

            sum = sum + score;
        }

        double average = (double) sum / 10;

        System.out.println("Cem: " + sum);
        System.out.println("Orta bal: " + average);

        if (average > 70) {
            System.out.println("Sinif ugurludur.");
        } else {
            System.out.println("Elave ise ehtiyac var.");
        }
    }
}