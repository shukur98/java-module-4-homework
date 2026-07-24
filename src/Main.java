public class Main {

  public static void main(String[] args) {

    System.out.println("PDF sənədi yaradılır:");

    PDFSened pdfSened =
            new PDFSened("Aylıq hesabat");

    pdfSened.capEt();

    System.out.println("\nWord sənədi yaradılır:");

    WordSened wordSened =
            new WordSened("İclas protokolu");

    wordSened.capEt();
  }
}