/*Müştərinin bank məlumatlarını 5 fərqli tipdə dəyişənə yazıb ekrana çap edin:
        • Müştəri adı — String
• Hesab nömrəsi — int
• Balans (məsələn 3842.50) — double
• Hesab aktiv mi? — boolean
• Hesab növü (məsələn "Əmanət") — String
Çap formatı: hər məlumat ayrı sətirdə, sol tərəfə sabit məsafə ilə hizalanmış olsun.
        💡 İpucu: Hizalamaq üçün boşluq əlavə edin: "Müştəri: " + ad */

public class Tapsirig1 {
    public static void main (String[] args) {
        String musteriAdi = "Shukur Huseynov";
        int hesabNomresi = 12345678;
        double balans = 930.98;
        boolean hesabAktivdir=true;
        String hesabNovu= "Əmanət";

        System.out.println("Musteri adi: " +musteriAdi);
        System.out.println("Hesab Nomresi: " +hesabNomresi);
        System.out.println("Balans: " +balans);
        System.out.println("Hesab Status: " + hesabAktivdir);
        System.out.println("Hesab növü: " + hesabNovu);






    }

}
