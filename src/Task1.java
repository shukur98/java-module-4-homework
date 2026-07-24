import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Bali daxil edin: ");
        int score = input.nextInt();
        if (score >= 90) {
            System.out.println("Bal: " + score + " Qiymet: Ela");
        }
        else if (score >= 70) {
            System.out.println("Bal: " + score + " Qiymet: Yaxsi");
        }
        else if (score >= 50) {
            System.out.println("Bal: " + score + " Qiymet: Kafi");
        }
        else {
            System.out.println("Bal: " + score + " Qiymet: Qeyri-kafi");
        }
    }
}