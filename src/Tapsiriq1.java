import java.util.Scanner;

public class Tapsiriq1 {
    public static void main(String[] args) {
// Tapşırıq 1: Ədədin cüt/tək və müsbət/mənfi/sıfır olduğunu yoxlayırıq.

        Scanner sc = new Scanner(System.in);

        System.out.print("Tam eded daxil edin: ");
        int eded = sc.nextInt();

        if (eded % 2 == 0) {
            System.out.println("Eded cutdur");
        } else {
            System.out.println("Eded tekdir");
        }

        if (eded > 0) {
            System.out.println("Eded musbetdir");
        } else if (eded < 0) {
            System.out.println("Eded menfidir");
        } else {
            System.out.println("Eded sifirdir");
        }

        sc.close();
    }
}