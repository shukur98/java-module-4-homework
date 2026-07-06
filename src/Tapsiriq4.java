import java.util.Scanner;

public class Tapsiriq4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("a ededini daxil edin: ");
        int a = sc.nextInt();

        System.out.print("b ededini daxil edin: ");
        int b = sc.nextInt();

        System.out.println("Ilkin veziyyet:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        a = a + b;
        System.out.println("1-ci addimden sonra:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        b = a - b;
        System.out.println("2-ci addimden sonra:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        a = a - b;
        System.out.println("3-cu addimden sonra:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        sc.close();
    }
}