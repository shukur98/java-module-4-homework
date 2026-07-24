public abstract class Hesab {

    protected double balans;

    public Hesab(double balans) {
        this.balans = balans;
    }

    public void balansGoster() {
        System.out.println("Hesabın balansı: " + balans + " AZN");
    }

    public abstract void faizHesabla();
}