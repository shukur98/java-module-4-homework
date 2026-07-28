import java.util.ArrayList;

public class Task6 {
    public static void main(String[] args) {
        ArrayList<Integer> emeliyyatlar = new ArrayList<>();

        emeliyyatlar.add(100);
        emeliyyatlar.add(250);
        emeliyyatlar.add(400);
        emeliyyatlar.add(150);
        emeliyyatlar.add(300);

        int umumiCem = 0;

        for (Integer meblegh : emeliyyatlar) {
            umumiCem += meblegh;
        }

        System.out.println("Ümumi məbləğ: " + umumiCem + " AZN");

        emeliyyatlar.clear();

        System.out.println("Siyahı boşdur: " + emeliyyatlar.isEmpty());
    }
}