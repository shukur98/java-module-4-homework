public class FaylMenecer
        implements Yuklene, Endirile {

    private String faylAdi;

    public FaylMenecer(String faylAdi) {
        this.faylAdi = faylAdi;
    }

    @Override
    public void yukle() {
        System.out.println(
                faylAdi + " faylı sistemə yükləndi."
        );
    }

    @Override
    public void endir() {
        System.out.println(
                faylAdi + " faylı sistemdən endirildi."
        );
    }
}