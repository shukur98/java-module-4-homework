public class Tapsirig13 {
    public static void main(String[] args) {
      /*  String metn = " Java proqramlaşdırma dili çox güclüdür! "

        Yalnız String metodları ilə aşağıdakıları tapıb çap edin:

        Trim-dən əvvəl və sonra uzunluq — fərqi nədir?
        "Java" sözü varmı? Böyük hərflə yazanda da varmı?
                "proqramlaşdırma" sözünü "programming" ilə əvəz edin
        İlk 4 hərf nədir? (substring ilə)
        "!" işarəsi varmı?
        Bütün mətn kiçik hərflə, trim edilmiş şəkildə çap edin*/
        String metn = " Java proqramlaşdırma dili çox güclüdür! ";
        int trimdenEvvel = metn.length();
        int trimdenSonra = metn.trim().length();
        int ferq = trimdenEvvel - trimdenSonra;

        boolean javaVarmi = metn.contains("Java");
        boolean boyukHerfleJavaVarmi = metn.toUpperCase().contains("JAVA");

        String evezEdilmisMetn = metn.replace("proqramlaşdırma", "programming");

        String ilk4Herf = metn.trim().substring(0, 4);

        boolean nidaVarmi = metn.contains("!");

        String kicikVeTrim = metn.trim().toLowerCase();

        System.out.println("Trimdən əvvəl uzunluq: " + trimdenEvvel);
        System.out.println("Trimdən sonra uzunluq: " + trimdenSonra);
        System.out.println("Fərq: " + ferq);

        System.out.println("Java sözü var mı: " + javaVarmi);
        System.out.println("Böyük hərflə yazanda JAVA var mı: " + boyukHerfleJavaVarmi);

        System.out.println("Əvəz edilmiş mətn: " + evezEdilmisMetn);

        System.out.println("İlk 4 hərf: " + ilk4Herf);

        System.out.println("! işarəsi var mı: " + nidaVarmi);

        System.out.println("Kiçik hərflə və trim edilmiş: " + kicikVeTrim);

    }
}