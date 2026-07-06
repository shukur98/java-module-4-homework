import java.util.Scanner;

public class Tapsiriq5 {
    public static void main(String[] args) {
// Tapşırıq 5: Gün nömrəsinə görə gün adını switch ilə tapırıq.
        // 6 və 7 üçün fall-through istifadə olunur.

        Scanner sc = new Scanner(System.in);

        System.out.print("Gun nomresini daxil edin (1-7): ");
        int gun = sc.nextInt();

        switch (gun) {
            case 1:
                System.out.println("Bazar ertesi");
                break;
            case 2:
                System.out.println("Cersenbe axsami");
                break;
            case 3:
                System.out.println("Cersenbe");
                break;
            case 4:
                System.out.println("Cume axsami");
                break;
            case 5:
                System.out.println("Cume");
                break;
            case 6:
            case 7:
                if (gun == 6) {
                    System.out.println("Senbe");
                } else {
                    System.out.println("Bazar");
                }
                System.out.println("Hefte sonu!");
                break;
            default:
                System.out.println("Yanlis gun nomresi");
        }

        sc.close();
    }
}