public class Tapsirig9 {
    public static void main(String[] args) {
        String kod = "  abb-2024  ";

        System.out.println(kod.length());                    // ? — gözlənilən: 8
        // Əsl nəticə: 12
        // Çünki əvvəl və sondakı boşluqlar da uzunluğa daxildir.
        // "abb-2024" özü 8 simvoldur, amma 2 boşluq əvvəl + 2 boşluq sonra = 12.


        System.out.println(kod.contains("ABB"));              // ? — gözlənilən: true
        // Əsl nəticə: false
        // Çünki contains() böyük-kiçik hərfə həssasdır.
        // kod içində "abb" var, amma biz "ABB" axtarırıq.


        System.out.println(kod.trim() == "abb-2024");         // ? — gözlənilən: true

        // bunu ozumde basa dusmedim )) eslinde sualim var -
        // sual: == mətnin özünü yox, obyektin yaddaş yerini müqayisə edir. -  == ne ucun?
        // sual: String üçün .equals() istifadə olunmalıdır. - basqa variant ne ucun olmaz.


        System.out.println(kod.toUpperCase().contains("ABB")); // ? — gözlənilən: true

        // Əsl nəticə: true
        // Çünki kod əvvəl böyük hərfə çevrilir: "  ABB-2024  "
        // Sonra içində "ABB" olub-olmadığı yoxlanır.


    }
}
