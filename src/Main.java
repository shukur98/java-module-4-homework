public class Main {

  public static void main(String[] args) {

    System.out.println("Depozit hesabı:");

    Depozit depozit = new Depozit(1000);
    depozit.balansGoster();
    depozit.faizHesabla();

    System.out.println("\nKredit hesabı:");

    Kredit kredit = new Kredit(2000);
    kredit.balansGoster();
    kredit.faizHesabla();

        /*
        Aşağıdakı kod xəta verəcək,
        çünki abstract class-dan obyekt yaratmaq olmaz:

        Hesab hesab = new Hesab(500);
        */
  }
}