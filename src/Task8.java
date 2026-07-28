import java.util.HashMap;

public class Task8 {
    public static void main(String[] args) {
        HashMap<String, Integer> filiallar = new HashMap<>();

        filiallar.put("Bakı", 120);
        filiallar.put("Gəncə", 85);
        filiallar.put("Sumqayıt", 95);
        filiallar.put("Şəki", 60);

        System.out.println("Cüt sayı: " + filiallar.size());

        for (String filial : filiallar.keySet()) {
            System.out.println(filial + " → " + filiallar.get(filial));
        }

        filiallar.remove("Şəki");

        System.out.println(
                "Silinmədən sonra cüt sayı: " + filiallar.size()
        );
    }
}