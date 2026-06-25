public class Tapsirig13 {
    public static void main(String[] args) {
        int yas1 = 34;
        double gelir1 = 1500;
        double mebleg1 = 10000;
        boolean tarix1 = true;

        boolean uygun1 = (yas1 >= 21 && yas1 <= 65)
                && (gelir1 > 800)
                && (mebleg1 >= 300 && mebleg1 <= 50000)
                && tarix1;

        System.out.println("Müştəri 1 kreditə uyğundur? " + uygun1);

        int yas2 = 19;
        double gelir2 = 950;
        double mebleg2 = 3000;
        boolean tarix2 = true;

        boolean uygun2 = (yas2 >= 21 && yas2 <= 65)
                && (gelir2 > 800)
                && (mebleg2 >= 300 && mebleg2 <= 50000)
                && tarix2;

        System.out.println("Müştəri 2 kreditə uyğundur? " + uygun2);

        int yas3 = 45;
        double gelir3 = 750;
        double mebleg3 = 7000;
        boolean tarix3 = false;

        boolean uygun3 = (yas3 >= 21 && yas3 <= 65)
                && (gelir3 > 800)
                && (mebleg3 >= 300 && mebleg3 <= 50000)
                && tarix3;

        System.out.println("Müştəri 3 kreditə uyğundur? " + uygun3);
    }
}