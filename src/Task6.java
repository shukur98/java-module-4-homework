import java.util.Scanner;

public class Task6 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Mobil nomrenin kodunu daxil edin: ");
        int code = input.nextInt();

        if (code == 50 || code == 51) {
            System.out.println("Azercell");
        } else if (code == 55 || code == 99) {
            System.out.println("Bakcell");
        } else if (code == 70 || code == 77) {
            System.out.println("Nar");
        } else {
            System.out.println("Namelum operator");
        }
    }
}