public class Depozit extends Hesab {

    public Depozit(double balans) {
        super(balans);
    }

    @Override
    public void faizHesabla() {
        double faiz = balans * 0.05;

        System.out.println(
                "Depozit üzrə 5% faiz: " + faiz + " AZN"
        );
    }
}