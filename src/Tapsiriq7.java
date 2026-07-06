import java.util.Scanner;

public class Tapsiriq7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ondalikli eded daxil edin: ");
        double eded = sc.nextDouble();

        int castingNetice = (int) eded;
        long roundNetice = Math.round(eded);

        System.out.println("Daxil edilen eded: " + eded);
        System.out.println("(int) casting neticesi: " + castingNetice);
        System.out.println("Math.round() neticesi: " + roundNetice);

        // (int) casting ondalikli hisseni kesir.
        // Math.round() ise riyazi qayda ile yuvarlayir.
        // Meselen 4.7 -> casting 4, Math.round 5.
        // Menfi ededlerde de ferq ola biler: -4.7 -> casting -4, Math.round -5.

        sc.close();
    }
}