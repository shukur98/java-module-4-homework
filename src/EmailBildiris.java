public class EmailBildiris extends Bildiris {

    @Override
    public void gonder() {
        super.gonder();
        System.out.println("Bildiriş email vasitəsilə göndərildi.");
    }
}