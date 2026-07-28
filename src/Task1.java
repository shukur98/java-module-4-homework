import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        int umumiXerc = 1240;
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Əməliyyat sayını daxil edin: ");
            int emeliyyatSayi = scanner.nextInt();

            int ortaMebleg = umumiXerc / emeliyyatSayi;

            System.out.println("Orta əməliyyat məbləği: " + ortaMebleg + " AZN");
        } catch (ArithmeticException e) {
            System.out.println("Əməliyyat sayı sıfır ola bilməz");
        } catch (Exception e) {
            System.out.println("Xəta baş verdi");
        } finally {
            System.out.println("Hesabat tamamlandı");
            scanner.close();
        }
    }
}