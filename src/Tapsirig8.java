public class Tapsirig8 {
    public static void main(String[] args) {
        int yas = 25;
        double gelir = 1200.0;
        boolean tarix = true;

        // Kredit şərti:
        // yaş 21-65 arası olmalıdır
        // gəlir 800-dən çox olmalıdır
        // tarix true olmalıdır

        boolean yasUygun = yas >= 21 && yas <= 65;
        // Əvvəl səhv idi: yas > 21
        // Çünki yas > 21 yazanda 21 yaşlı müştəri uyğun sayılmır.
        // Amma şərtdə 21 yaş daxil olmalıdır.

        boolean gelirUygun = gelir > 800;
        // Bu düzdür.
        // Çünki gəlir 800-dən çox olmalıdır.

        boolean uygun = yasUygun && gelirUygun && tarix;
        // Əvvəl səhv idi: yasUygun || gelirUygun || tarix
        // Çünki || yazanda bir şərt doğru olsa kifayət edir.
        // Amma kredit üçün yaş da, gəlir də, tarix də uyğun olmalıdır.
        // Ona görə && istifadə olunur.

        System.out.println("Yaş uyğun: " + yasUygun);
        System.out.println("Gəlir uyğun: " + gelirUygun);
        System.out.println("Kredit: " + uygun);
    }
}