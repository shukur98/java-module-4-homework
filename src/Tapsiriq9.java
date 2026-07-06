import java.util.Scanner;

public class Tapsiriq9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Celsius derecesini daxil edin: ");
        int c = sc.nextInt();

        double fYanlis = c * 9 / 5 + 32;
        double fDuzgun = c * 9.0 / 5 + 32;

        System.out.println("Yanlis variant: " + fYanlis);
        System.out.println("Duzgun variant: " + fDuzgun);

        // Yanlis variantda 9 / 5 int bolmedir ve netice 1 olur.
        // Duzgun variantda 9.0 / 5 double bolmedir ve netice 1.8 olur.
        // Ona gore 9.0 yazmaq daha dogrudur.
        sc.close();
    }
}