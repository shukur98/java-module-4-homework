import java.util.HashMap;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        HashMap<String, String> musteriler = new HashMap<>();

        musteriler.put("M001", "Anar");
        musteriler.put("M002", "Leyla");
        musteriler.put("M003", "Kamran");
        musteriler.put("M004", "Aysel");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Müştəri kodunu daxil edin: ");
        String musteriKodu = scanner.nextLine();

        if (musteriler.containsKey(musteriKodu)) {
            System.out.println("Müştəri adı: " + musteriler.get(musteriKodu));
        } else {
            System.out.println("Belə müştəri tapılmadı");
        }

        scanner.close();
    }
}