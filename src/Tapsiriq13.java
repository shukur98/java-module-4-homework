import java.util.Scanner;

public class Tapsiriq13 {
    public static void main(String[] args) {
// Tapşırıq 13: Çəki və boya görə BMI hesablayırıq və kateqoriyanı çap edirik.

        Scanner sc = new Scanner(System.in);

        System.out.print("Cekini daxil edin (kq): ");
        double ceki = sc.nextDouble();

        System.out.print("Boyu daxil edin (metr ile, meselen 1.76): ");
        double boy = sc.nextDouble();

        double bmi = ceki / (boy * boy);

        System.out.printf("BMI: %.2f%n", bmi);

        if (bmi < 18.5) {
            System.out.println("Ariq");
        } else if (bmi <= 24.9) {
            System.out.println("Normal");
        } else if (bmi <= 29.9) {
            System.out.println("Artiq cekili");
        } else {
            System.out.println("Piylenme");
        }

        sc.close();
    }
}