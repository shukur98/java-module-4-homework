public class Main {

  public static void main(String[] args) {

    System.out.println("1. Adi bildiriş:");
    Bildiris bildiris = new Bildiris();
    bildiris.gonder();

    System.out.println("\n2. Email bildirişi:");
    EmailBildiris emailBildiris = new EmailBildiris();
    emailBildiris.gonder();

    System.out.println("\n3. Təcili email bildirişi:");
    TeciliEmailBildiris teciliEmailBildiris =
            new TeciliEmailBildiris();

    teciliEmailBildiris.gonder();
  }
}