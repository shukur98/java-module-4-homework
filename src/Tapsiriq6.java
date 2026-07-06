import java.util.Scanner;

public class Tapsiriq6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ededi String kimi daxil edin: ");
        String ededMetn = sc.next();

        int eded = Integer.parseInt(ededMetn);

        int netice = eded + 100;

        String neticeMetn = String.valueOf(netice);

        System.out.println("String olaraq daxil edilen deyer: " + ededMetn);
        System.out.println("int-e cevrilmis deyer: " + eded);
        System.out.println("Riyazi emeliyyatdan sonra netice: " + netice);
        System.out.println("Neticenin String formasi: " + neticeMetn);
        System.out.println("String uzunlugu: " + neticeMetn.length());
        sc.close();
    }
}