public class Kredit extends Hesab {

    public Kredit(double balans) {
        super(balans);
    }

    @Override
    public void faizHesabla() {
        double faiz = balans * 0.12;

        System.out.println(
                "Kredit üzrə 12% faiz: " + faiz + " AZN"
        );
    }
}