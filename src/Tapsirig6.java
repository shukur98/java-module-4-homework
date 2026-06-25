public class Tapsirig6 {
    public static void main(String[] args) {
        int a = 17;
        int b = 5;

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        // İzah:
        // int / int = int olur.
        // 17 / 5 = 3, çünki Java tam hissəni saxlayır, ondalığı atmır.
        // 17 % 5 = 2, çünki 17 = 5 * 3 + 2
    }
}
