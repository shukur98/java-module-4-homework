public class Tapsirig4 {
    public static void main(String[] args) {
      /* int a = 15, b = 40 dəyişənləri verilib. Üçüncü bir müvəqqəti dəyişən (temp) istifadə edərək a və b-nin dəyərini bir-biri ilə dəyişin.

        Proqram bu çıxışı verməlidir:
        Əvvəl: a=15, b=40 Sonra: a=40, b=15
        Addımlar: temp = a → a = b → b = temp. Hər addımda nə baş verdiyini şərh kimi yazın. */
        int a = 15, b = 40;

        System.out.println("Əvvəl: a=" + a + ", b=" + b + " ");

        int temp = a;   // temp = 15 oldu
        a = b;          // a = 40 oldu
        b = temp;       // b = 15 oldu

        System.out.println("Sonra: a=" + a + ", b=" + b);
    }
}
// soutda bu stringler adami birteher edir.//
