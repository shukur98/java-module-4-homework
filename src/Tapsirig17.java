public class Tapsirig17 {
    public static void main(String[] args) {
        String s1 = "test";
        String s2 = "test";
        String s3 = "TEST";

        System.out.println("s1.equals(s2): " + s1.equals(s2));
        System.out.println("s1.equals(s3): " + s1.equals(s3));
        System.out.println("s1.equalsIgnoreCase(s3): " + s1.equalsIgnoreCase(s3));
        System.out.println("s1.equals(\" test \".trim()): " + s1.equals(" test ".trim()));

        String s4 = new String("test");

        System.out.println("s1 == s2: " + (s1 == s2));
        System.out.println("s1 == s4: " + (s1 == s4));
        System.out.println("s1.equals(s4): " + s1.equals(s4));
    }
}
