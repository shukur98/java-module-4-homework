public class Tapsirig3 {
    public static void main(String[] args) {
        //Hər println sətri nə çap edər? Proqramı çalışdırmadan əvvəl hər cavabı yanına yazın. Sonra IntelliJ-də yoxlayın və səhvlərinizi işarələyin.
        int     a = 8,  b = 3;
        boolean p = true, q = false;
        String  s = "QA";

        System.out.println(a + b);           // 11
        System.out.println(a - b * 2);      // 2
        System.out.println(a / b);           // 2
        System.out.println(a % b);           // 2
        System.out.println(p && q);          // false
        System.out.println(p || q);          // true
        System.out.println(!p && !q);        // false
        System.out.println(a > 5 || b > 5);  // false
        System.out.println(s + a + b);       // "QA11" burda sehv etdim. ama sonra anladim, cunki basdan baslayaraq gorur, yeni s=QA dise artiq onda string olur sonra + ne olurs string olaraq levae olunur.
        System.out.println(a + b + s);       // "11QA"
    }
}

//Son 2 sətir — fərq varmı? s + a + b ilə a + b + s eyni çıxışı verirmi? Cavabınızı şərh kimi yazın.//
