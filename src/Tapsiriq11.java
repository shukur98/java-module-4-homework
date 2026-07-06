import java.util.Scanner;

public class Tapsiriq11 {
    public static void main(String[] args) {
// Tapşırıq 11: Bir hərfin sait və ya samit olduğunu switch ilə yoxlayırıq.

        Scanner sc = new Scanner(System.in);

        System.out.print("Bir herf daxil edin: ");
        String metn = sc.next();

        char herf = metn.charAt(0);

        switch (herf) {
            case 'a':
            case 'A':
            case 'e':
            case 'E':
            case 'i':
            case 'I':
            case 'o':
            case 'O':
            case 'u':
            case 'U':
                System.out.println("Sait");
                break;
            default:
                System.out.println("Samit");
        }

        sc.close();
    }
}