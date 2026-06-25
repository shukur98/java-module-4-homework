public class Tapsirig7 {
    public static void main(String[] args) {
        double mebleg = 8000.0;
        double illikFaiz = 15.0;
        int muddetAy = 12;

        double umumiFaiz = mebleg * (illikFaiz / 100);
        double umumiOdenis = mebleg + umumiFaiz;
        double aylikOdenis = umumiOdenis / muddetAy;

        System.out.println("Kredit məbləği: " + mebleg + " AZN");
        System.out.println("İllik faiz: " + illikFaiz + " %");
        System.out.println("Müddət: " + muddetAy + " ay");

        System.out.println("Ümumi faiz: " + umumiFaiz + " AZN");
        System.out.println("Ümumi ödəniş: " + umumiOdenis + " AZN");
        System.out.println("Aylıq ödəniş: " + aylikOdenis + " AZN");
    }
}
