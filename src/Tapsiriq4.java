import java.util.Scanner;

public class Tapsiriq4 {
    public static void main(String[] args) {
// Tapşırıq 4: İlin uyğun il olub-olmadığını ternary operator ilə yoxlayırıq.

        Scanner sc = new Scanner(System.in);

        System.out.print("Il daxil edin: ");
        int il = sc.nextInt();

        boolean uygunIl = (il % 4 == 0 && il % 100 != 0) || (il % 400 == 0);

        System.out.println(uygunIl ? "Uygun il" : "Uygun deyil");

        sc.close();
    }
}