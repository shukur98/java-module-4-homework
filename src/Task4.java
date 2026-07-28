public class Task4 {
    public static void main(String[] args) {
        try {
            nagdCixar(1500.0);
        } catch (LimitKecildiException e) {
            System.out.println(e.getMessage());
        }

        try {
            nagdCixar(2500.0);
        } catch (LimitKecildiException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void nagdCixar(double meblegh)
            throws LimitKecildiException {

        double gunlukLimit = 2000.0;

        if (meblegh > gunlukLimit) {
            throw new LimitKecildiException(
                    "Gündəlik 2000 AZN nağd çıxarma limiti keçildi"
            );
        }

        System.out.println("Nağd çıxarıldı: " + meblegh + " AZN");
    }
}