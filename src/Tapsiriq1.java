import java.util.Scanner;

public class Tapsiriq1 {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                System.out.print("Birinci tam ededi daxil edin: ");
                int a = sc.nextInt();

                System.out.print("Ikinci tam ededi daxil edin: ");
                int b = sc.nextInt();

                int cem = a + b;
                int ferq = a - b;
                int hasil = a * b;
                int bolme = a / b;
                int qaliq = a % b;

                System.out.println("Toplama: " + cem);
                System.out.println("Cixma: " + ferq);
                System.out.println("Vurma: " + hasil);
                System.out.println("Bolme: " + bolme);
                System.out.println("Qaliq: " + qaliq);

                // int / int = int olur. Meselen 17 / 5 = 3, 3.4 deyil.
                // Cunki Java ondalikli hisseni atmish olur.

                sc.close();
            }
        }
