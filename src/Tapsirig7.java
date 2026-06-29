public class Tapsirig7 {
    public static void main(String[] args) {
        /* Aşağıdakı hər cümləni bir boolean dəyişəninə çevirin və çap edin. Dəyişən adını mənalı seçin.

"Temperatur 36-dan çox, 37.5-dən azdır" — double temp = 36.8
"Sürət 0-dan çox, 120-dən az VƏ YA yanacaq 0-dan çoxdur" — int surет = 95, yanacaq = 0
"Hesab aktiv deyil VƏ ya balans mənfidir" — boolean aktiv = false, double balans = -50.0
"Ad boş deyil (uzunluğu 0-dan çoxdur) VƏ yaş 18-dən böyükdür" — String ad = "Anar", int yas = 22
💡
String uzunluğu üçün: ad.length() > 0. Hər boolean-ı ayrı sətirdə çap edin. */

        double temp = 36.8;
        boolean temperatur = temp > 36 && temp < 37.5;
        System.out.println(temperatur);


        int suret = 95;
        int yanacaq = 0;
        boolean masin = (suret > 0 && suret < 120) || yanacaq > 0;
        System.out.println(masin);


        boolean aktiv = false;
        double balans = -50.0;
        boolean hesab = !aktiv || balans < 0;
        System.out.println(hesab);


        String ad = "Anar";
        int yas = 22;
        boolean qeydiyyat = ad.length() > 0 && yas > 18;
        System.out.println(qeydiyyat);
    }
}
