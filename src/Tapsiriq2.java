import java.util.Scanner;

public class Tapsiriq2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Kredit meblegini daxil edin: ");
        double mebleg = sc.nextDouble();

        System.out.print("Illik faiz faizini daxil edin: ");
        double faiz = sc.nextDouble();

        System.out.print("Muddeti ay olaraq daxil edin: ");
        int muddetAy = sc.nextInt();

        double umumiFaiz = mebleg * (faiz / 100);
        double umumiOdenis = mebleg + umumiFaiz;
        double ayliqOdenis = umumiOdenis / muddetAy;

        System.out.println("Umumi faiz: " + umumiFaiz + " AZN");
        System.out.println("Umumi odenis: " + umumiOdenis + " AZN");
        System.out.println("Ayliq odenis: " + ayliqOdenis + " AZN");

        sc.close();
    }
}