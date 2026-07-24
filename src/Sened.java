public abstract class Sened {

    protected String baslik;

    public Sened(String baslik) {
        this.baslik = baslik;

        System.out.println(
                "Sened class-ının konstruktoru işlədi: " + baslik
        );
    }

    public abstract void capEt();
}