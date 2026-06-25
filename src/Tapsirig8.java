public class Tapsirig8 {
    public static void main(String[] args) {
        int celsius1 = 0;
        double fahrenheit1Yanlis = celsius1 * 9 / 5 + 32;
        double fahrenheit1Duzgun = celsius1 * 9.0 / 5 + 32;

        System.out.println("0°C yanlış int hesabı: " + fahrenheit1Yanlis);
        System.out.println("0°C düzgün double hesabı: " + fahrenheit1Duzgun);

        int celsius2 = 100;
        double fahrenheit2Yanlis = celsius2 * 9 / 5 + 32;
        double fahrenheit2Duzgun = celsius2 * 9.0 / 5 + 32;

        System.out.println("100°C yanlış int hesabı: " + fahrenheit2Yanlis);
        System.out.println("100°C düzgün double hesabı: " + fahrenheit2Duzgun);

        int celsius3 = 37;
        double fahrenheit3Yanlis = celsius3 * 9 / 5 + 32;
        double fahrenheit3Duzgun = celsius3 * 9.0 / 5 + 32;

        System.out.println("37°C yanlış int hesabı: " + fahrenheit3Yanlis);
        System.out.println("37°C düzgün double hesabı: " + fahrenheit3Duzgun);

        // İzah:
        // 9 / 5 = 1, çünki hər ikisi int-dir.
        // 9.0 / 5 = 1.8, çünki 9.0 double-dır.
        // Ən yaxşı yazılış: celsius * 9.0 / 5 + 32
    }
}