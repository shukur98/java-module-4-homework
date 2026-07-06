import java.util.Scanner;

public class Tapsiriq7 {
    public static void main(String[] args) {
// Tapşırıq 7: Kredit qərarı üçün yaş, gəlir və məbləğ şərtlərini yoxlayırıq.

        Scanner sc = new Scanner(System.in);

        System.out.print("Yasinizi daxil edin: ");
        int yas = sc.nextInt();

        System.out.print("Ayliq gelirinizi daxil edin: ");
        double ayliqGelir = sc.nextDouble();

        System.out.print("Kredit meblegini daxil edin: ");
        double kreditMeblegi = sc.nextDouble();

        if (yas < 21 || yas > 65) {
            System.out.println("Redd edildi: yas uygun deyil");
        } else if (ayliqGelir <= 800) {
            System.out.println("Redd edildi: gelir uygun deyil");
        } else if (kreditMeblegi < 300 || kreditMeblegi > 50000) {
            System.out.println("Redd edildi: kredit meblegi uygun deyil");
        } else {
            System.out.println("TESDIQ EDILDI");
        }

        sc.close();
    }
}