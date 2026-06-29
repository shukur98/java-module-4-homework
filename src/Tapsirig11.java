import java.util.Locale;

public class Tapsirig11 {
    public static void main(String[] args) {
        /*İstifadəçi parolu: String parol = "Abb@2024"

Bu parol üçün aşağıdakı yoxlamaları ayrı boolean dəyişənlərə yazıb çap edin:

Uzunluğu 8-dən çoxdur? (uzunUygun)
"@" simvolu var mı? (xarakterVar)
Böyük hərfə çevirdikdə "ABB" ilə başlayırmı? (abbIleBaslayir)
Rəqəm var mı — "2024" hissəsi mövcuddur? (reqemVar)
Parol güclüdür mi? (yuxarıdakı 4 şərt hamısı true) (gucluParol)
💡
parol.toUpperCase().startsWith("ABB") — əvvəlcə böyük hərfə çevirin, sonra yoxlayın.*/

        String parol = "Abb@2024";

        boolean uzunUygun = parol.length() > 8;
        boolean xarakterVar = parol.contains("@");
        boolean abbIleBaslayir = parol.toUpperCase().startsWith("ABB"); // ne ucun starts with den sonra ("ABB") yaziriq?
        boolean reqemVar = parol.contains("2024"); // bes deyekki men 2024 u gormurem, umumiyyetle reqem olub olmadigini "2024"yazmadan nece yoxlaya bilerem?

        boolean gucluParol = uzunUygun && xarakterVar && abbIleBaslayir && reqemVar;

        System.out.println("Uzunluq 8-den coxdur: " + uzunUygun);
        System.out.println("@ simvolu var: " + xarakterVar);
        System.out.println("ABB ile baslayir: " + abbIleBaslayir);
        System.out.println("2024 var: " + reqemVar);
        System.out.println("Parol gucludur: " + gucluParol);
    }
}
