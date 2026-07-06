import java.util.Scanner;

public class Tapsiriq5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Bir tam eded daxil edin: ");
        int tamEded = sc.nextInt();

        double doubleEded = tamEded; // widening - avtomatik cevrilme

        System.out.println("int deyer: " + tamEded);
        System.out.println("double deyer: " + doubleEded);

        System.out.print("Bir ondalikli eded daxil edin: ");
        double ondalikliEded = sc.nextDouble();

        int kesilmisEded = (int) ondalikliEded; // narrowing - el ile cevrilme

        System.out.println("double deyer: " + ondalikliEded);
        System.out.println("int-e cevrilmis deyer: " + kesilmisEded);

        // Narrowing zamani ondalikli hisse yuvarlanmir, sadece kesilir.
        // Meselen 9.87 -> 9 olur.
        sc.close();
    }
}