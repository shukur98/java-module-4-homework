public class Tapsirig4 {
    public static void main(String[] args) {
        int yas = 25; // Xəta 1: Java-da int kiçik hərflə yazılır, Int səhvdir.

        String sehir = "Baku"; // Xəta 2: String dəyəri mütləq ikiqat dırnaq içində olmalıdır.

        double kreditMeblegi = 5000; // Xəta 3: Variable adında boşluq olmaz. camelCase istifadə etdik.

        boolean aktiv = true; // Xəta 4: boolean dəyərləri true/false kiçik hərflə yazılır.

        final int LIMIT = 100;
        // LIMIT = 200; // Xəta 5: final dəyişənin dəyərini dəyişmək olmaz.

        System.out.println(yas); // Xəta 6: Sətir nöqtə ilə yox, ; ilə bitməlidir.
    }
}
