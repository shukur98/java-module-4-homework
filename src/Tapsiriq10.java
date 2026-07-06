import java.util.Scanner;

public class Tapsiriq10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ad-Soyad daxil edin: ");
        String adSoyad = sc.nextLine().trim();

        System.out.print("Yasinizi daxil edin: ");
        int yas = sc.nextInt();

        sc.nextLine();

        System.out.print("Illik geliri String kimi daxil edin: ");
        String gelirMetn = sc.nextLine().trim();

        double illikGelir = Double.parseDouble(gelirMetn);

        boolean adSoyadDuzgun = adSoyad.contains(" ") && adSoyad.length() >= 5;
        boolean yasDuzgun = yas >= 18 && yas <= 70;
        boolean gelirDuzgun = illikGelir >= 3000;

        boolean muracietQebul = adSoyadDuzgun && yasDuzgun && gelirDuzgun;

        System.out.println("=================================");
        System.out.printf("Ad-Soyad: %s%n", adSoyad.toUpperCase());
        System.out.printf("Yas: %d%n", yas);
        System.out.printf("Illik gelir: %.2f AZN%n", illikGelir);
        System.out.println("---------------------------------");
        System.out.println("Ad-Soyad serti: " + adSoyadDuzgun);
        System.out.println("Yas serti: " + yasDuzgun);
        System.out.println("Gelir serti: " + gelirDuzgun);
        System.out.println("---------------------------------");
        System.out.printf("Son qerar: %s%n", muracietQebul);
        System.out.println("=================================");
        sc.close();
    }
}