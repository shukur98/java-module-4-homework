public class tapsiriqSonuncu {
    public static void main(String[] args) {
        // Sabitlər
        final int MIN_YAS = 18;
        final int MIN_PAROL_UZUNLUGU = 8;
        final double MIN_GELIR = 500.0;

        // İstifadəçi məlumatları
        String ad = "shukur";
        int yas = 27;
        double gelir = 750.0;
        String parol = "bank12345";
        String email = "shukur@mail.com";

        // Yoxlamalar
        boolean adBosDeyil = ad.length() > 0;
        boolean yasUyğundur = yas >= MIN_YAS;
        boolean gelirUyğundur = gelir > MIN_GELIR;
        boolean parolUyğundur = parol.length() >= MIN_PAROL_UZUNLUGU;
        boolean emailUyğundur = email.contains("@");

        // Bütün şərtlər true olmalıdır
        boolean qeydiyyatUgurludur = adBosDeyil
                && yasUyğundur
                && gelirUyğundur
                && parolUyğundur
                && emailUyğundur;

        // Adın baş hərfini böyük göstərmək
        String formatliAd = ad.substring(0, 1).toUpperCase() + ad.substring(1);

        // Çap
        System.out.println("Bank Mobil Tətbiq Qeydiyyat Yoxlaması");
        System.out.println("İstifadəçi adı: " + formatliAd);
        System.out.println("Ad boş deyil: " + adBosDeyil);
        System.out.println("Yaş uyğundur: " + yasUyğundur);
        System.out.println("Gəlir uyğundur: " + gelirUyğundur);
        System.out.println("Parol uzunluğu uyğundur: " + parolUyğundur);
        System.out.println("Email uyğundur: " + emailUyğundur);
        System.out.println("Qeydiyyat uğurludur? " + qeydiyyatUgurludur);

        // Sabit dəyişdirilə bilməz - test
        // MIN_YAS = 21;
        // Bu sətri açsan, error verəcək. Çünki final dəyişən dəyişdirilə bilməz.
    }
}