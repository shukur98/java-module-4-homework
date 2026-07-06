import java.util.Scanner;

public class Tapsiriq15 {
    public static void main(String[] args) {
// Tapşırıq 15: Parolun uzunluğuna görə gücünü yoxlayırıq.

        Scanner sc = new Scanner(System.in);

        System.out.print("Parol daxil edin: ");
        String parol = sc.nextLine();

        int uzunluq = parol.length();

        if (uzunluq == 0) {
            System.out.println("Parol bos ola bilmez");
        } else if (uzunluq < 6) {
            System.out.println("Zeif");
        } else if (uzunluq <= 9) {
            System.out.println("Orta");
        } else {
            System.out.println("Guclu");
        }

        sc.close();
    }
}