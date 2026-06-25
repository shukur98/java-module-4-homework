public class tapsiriqSonuncu {
    public static void main(String[] args) {
        String musteriAdi = "Shukur Huseynov";
        int yas = 27;
        double aylikGelir = 2500.0;

        double kreditMeblegi = 10000.0;
        int kreditMuddetiAy = 12;
        double illikFaiz = 15.0;

        boolean kreditTarixiYaxsidir = true;

        double umumiFaiz = kreditMeblegi * (illikFaiz / 100);
        double umumiOdenis = kreditMeblegi + umumiFaiz;
        double aylikOdenis = umumiOdenis / kreditMuddetiAy;
        double gelirNisbeti = (aylikOdenis / aylikGelir) * 100;

        boolean yasSerti = yas >= 21 && yas <= 65;
        boolean gelirSerti = aylikGelir > 800;
        boolean meblegSerti = kreditMeblegi >= 300 && kreditMeblegi <= 50000;
        boolean gelirNisbetiSerti = gelirNisbeti < 40;

        boolean kreditTesdiqlenir = yasSerti
                && gelirSerti
                && meblegSerti
                && gelirNisbetiSerti
                && kreditTarixiYaxsidir;

        System.out.println("===== MÜŞTƏRİ KREDİT HESABATI =====");

        System.out.println("Müştəri adı:          " + musteriAdi);
        System.out.println("Yaş:                  " + yas);
        System.out.println("Aylıq gəlir:          " + aylikGelir + " AZN");
        System.out.println("Kredit məbləği:       " + kreditMeblegi + " AZN");
        System.out.println("Kredit müddəti:       " + kreditMuddetiAy + " ay");
        System.out.println("İllik faiz:           " + illikFaiz + " %");
        System.out.println("Kredit tarixi yaxşı?: " + kreditTarixiYaxsidir);

        System.out.println("-----------------------------------");

        System.out.println("Ümumi faiz:           " + umumiFaiz + " AZN");
        System.out.println("Ümumi ödəniş:         " + umumiOdenis + " AZN");
        System.out.println("Aylıq ödəniş:         " + aylikOdenis + " AZN");
        System.out.println("Gəlirə nisbət:        " + gelirNisbeti + " %");

        System.out.println("-----------------------------------");

        System.out.println("Yaş şərti ödənilir?:              " + yasSerti);
        System.out.println("Gəlir şərti ödənilir?:            " + gelirSerti);
        System.out.println("Məbləğ şərti ödənilir?:           " + meblegSerti);
        System.out.println("Gəlirə nisbət 40%-dən azdır?:     " + gelirNisbetiSerti);
        System.out.println("Kredit tarixi uyğundur?:          " + kreditTarixiYaxsidir);

        System.out.println("-----------------------------------");

        System.out.println("Kredit təsdiqlənir?: " + kreditTesdiqlenir);
    }
}