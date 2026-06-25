public class Tapsirig16 {
    public static void main(String[] args) {
        String metn = " Salam, ABB Bank! ";

        System.out.println("Original mətn: [" + metn + "]");

        System.out.println("Uzunluğu trim-siz: " + metn.length());

        String temizMetn = metn.trim();
        System.out.println("trim() sonra uzunluğu: " + temizMetn.length());

        System.out.println("Böyük hərflə: " + metn.toUpperCase());
        System.out.println("Kiçik hərflə: " + metn.toLowerCase());

        System.out.println("\"ABB\" var mı? " + metn.contains("ABB"));
        System.out.println("\"bank\" var mı? " + metn.contains("bank"));

        System.out.println("\"Bank\" sözünü \"Kredit\" ilə əvəz et: " + metn.replace("Bank", "Kredit"));

        System.out.println("trim() sonra \"Salam\" ilə başlayır mı? " + temizMetn.startsWith("Salam"));
    }
}