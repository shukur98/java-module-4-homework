import java.util.ArrayList;

public class Task5 {
    public static void main(String[] args) {
        ArrayList<String> novbe = new ArrayList<>();

        novbe.add("Anar");
        novbe.add("Leyla");
        novbe.add("Kamran");
        novbe.add("Aysel");

        novbe.add(0, "VIP müştəri");

        String axtarilanAd = "Leyla";

        System.out.println(
                axtarilanAd + " növbədədir: " + novbe.contains(axtarilanAd)
        );

        novbe.set(2, "Nigar");

        for (int i = 0; i < novbe.size(); i++) {
            System.out.println(i + ": " + novbe.get(i));
        }
    }
}