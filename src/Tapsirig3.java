public class Tapsirig3 {
    public static void main(String[] args) {
        final int MIN_KREDIT_MEBLEGI = 300;
        final int MAX_KREDIT_MEBLEGI = 500000;
        final double ILLIK_STANDART_FAIZ = 10.9;
        final String BANK_QISA_ADI = "ABB";
        final int MAX_KREDIT_MUDDETI_AY = 60;

        System.out.println("Min kredit məbləği:     " + MIN_KREDIT_MEBLEGI + " AZN");
        System.out.println("Max kredit məbləği:     " + MAX_KREDIT_MEBLEGI + " AZN");
        System.out.println("İllik standart faiz:    " + ILLIK_STANDART_FAIZ + " %");
        System.out.println("Bankın qısa adı:        " + BANK_QISA_ADI);
        System.out.println("Max kredit müddəti:     " + MAX_KREDIT_MUDDETI_AY + " ay");

        // Aşağıdakı sətri açsan, IntelliJ xəta verəcək:
         // MIN_KREDIT_MEBLEGI = 500; // yoxlanildi ve xeta verdi....
    }
}

