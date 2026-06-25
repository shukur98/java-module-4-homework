public class Tapsirig18 {
    public static void main(String[] args) {
        String tamAd = "leyla hüseynova";

        String ad = tamAd.substring(0, 5);
        String soyad = tamAd.substring(6);

        String duzgunAd = ad.substring(0, 1).toUpperCase() + ad.substring(1);
        String duzgunSoyad = soyad.substring(0, 1).toUpperCase() + soyad.substring(1);

        String basHerflerBoyuk = duzgunAd + " " + duzgunSoyad;

        System.out.println("Baş hərflər böyük: " + basHerflerBoyuk);
        System.out.println("Ümumi uzunluğu: " + tamAd.length());
        System.out.println("Adın ilk 5 hərfi: " + tamAd.substring(0, 5));
        System.out.println("Boşluq varmı? " + tamAd.contains(" "));
        System.out.println("Ad \"leyla\" ilə başlayırmı? " + tamAd.startsWith("leyla"));
        System.out.println("Böyük hərflə tam ad: " + tamAd.toUpperCase());
    }
}