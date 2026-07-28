public class Task2 {
    static String kartSahibi;

    public static void main(String[] args) {
        kartSahibi = null;
        kartSahibiniYoxla();

        kartSahibi = "Shukur Huseynov";
        kartSahibiniYoxla();
    }

    public static void kartSahibiniYoxla() {
        try {
            System.out.println(
                    "Kart sahibinin adındakı simvol sayı: " + kartSahibi.length()
            );
        } catch (NullPointerException e) {
            System.out.println("Kart məlumatı tapılmadı");
        } finally {
            System.out.println("Sessiya bağlandı");
        }
    }
}