import java.util.Scanner;

public class Tapsiriq6 {
    public static void main(String[] args) {
// Tapşırıq 6: Sadə kalkulyator. İki double ədəd və əməliyyat işarəsi alınır.

        Scanner sc = new Scanner(System.in);

        System.out.print("Birinci ededi daxil edin: ");
        double birinciEded = sc.nextDouble();

        System.out.print("Ikinci ededi daxil edin: ");
        double ikinciEded = sc.nextDouble();

        System.out.print("Emeliyyat isaresini daxil edin (+, -, *, /): ");
        String emeliyyat = sc.next();

        switch (emeliyyat) {
            case "+":
                System.out.println("Netice: " + (birinciEded + ikinciEded));
                break;
            case "-":
                System.out.println("Netice: " + (birinciEded - ikinciEded));
                break;
            case "*":
                System.out.println("Netice: " + (birinciEded * ikinciEded));
                break;
            case "/":
                if (ikinciEded == 0) {
                    System.out.println("0-a bolmek olmaz!");
                } else {
                    System.out.println("Netice: " + (birinciEded / ikinciEded));
                }
                break;
            default:
                System.out.println("Naməlum emeliyyat isaresi!");
        }

        sc.close();
    }
}