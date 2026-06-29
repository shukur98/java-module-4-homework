public class Tapsirig5 {
    public static void main(String[] args) {
   /* 3 tələbənin balı int kimi verilib: bal1 = 78, bal2 = 91, bal3 = 84.

Orta balı hesablayın. Nəticə mütləq double olmalıdır — 84.0 kimi, 84 kimi deyil.

Yanlış yol: (bal1 + bal2 + bal3) / 3 — niyə yanlışdır? Şərh kimi yazın.

Düzgün yolu tapıb double orta = ... kimi yazın və çap edin.

int / int = int — bölmədə ən azı bir tərəf double olmalıdır. 3.0 və ya (double) cast istifadə edə bilərsiniz.


    */

   int bal1=78;
   int bal2=91;
   int bal3=84;

   double orta= (bal1+bal2+bal3)/3.0;

        System.out.println("Ortalama bal = " + orta);

        // Yanlış yol:
        // double orta = (bal1 + bal2 + bal3) / 3;
        // Çünki int / int = int olur, nəticə 84 çıxır, 84.333 çıxmır.
    }

}