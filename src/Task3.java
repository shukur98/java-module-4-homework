public class Task3 {
    public static void main(String[] args) {
        try {
            kocurmeEt(500.0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            kocurmeEt(-100.0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void kocurmeEt(double meblegh) {
        if (meblegh <= 0) {
            throw new IllegalArgumentException(
                    "Məbləğ sıfır və ya mənfi olduğu üçün qəbul edilmir"
            );
        }

        System.out.println("Köçürüldü: " + meblegh);
    }
}