import java.util.Scanner;

public class Tapsiriq8 {
    public static void main(String[] args) {
// Tapşırıq 8: Üç tərəfə görə üçbucağın mümkünlüyünü və növünü yoxlayırıq.

        Scanner sc = new Scanner(System.in);

        System.out.print("Birinci terefi daxil edin: ");
        double a = sc.nextDouble();

        System.out.print("Ikinci terefi daxil edin: ");
        double b = sc.nextDouble();

        System.out.print("Ucuncu terefi daxil edin: ");
        double c = sc.nextDouble();

        boolean ucbucaqMumkundur = a + b > c && a + c > b && b + c > a;

        if (!ucbucaqMumkundur) {
            System.out.println("Bele ucbucaq movcud deyil");
        } else if (a == b && b == c) {
            System.out.println("Berabertərəfli");
        } else if (a == b || a == c || b == c) {
            System.out.println("Beraberyanli");
        } else {
            System.out.println("Muxtelifterefli");
        }

        sc.close();
    }
}