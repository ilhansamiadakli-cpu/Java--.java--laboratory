/*
 * Nesne Yonelimli Programlama - Hafta 13
 * Ornek 3: Jenerikler (<T>), tur guvenligi ve otomatik kutulama
 *
 * Amac: Koleksiyonlarin kose parantezinin ne ise yaradigini gostermek.
 * Jenerik olmayan bir kap, icine konani Object olarak hatirlar; geri
 * alirken tur donusumu gerekir ve yanlis tur ancak CALISMA ANINDA
 * fark edilir. Jenerik kap ayni hatayi DERLEME ANINDA yakalar.
 *
 * Ikinci bolum, ilkel turlerin koleksiyonlara nasil girdigini
 * (autoboxing) ve bunun iki tuzagini gosterir.
 */
import java.util.ArrayList;
import java.util.List;

public class JenerikDemo {

    /* Jenerik olmayan kap: her sey Object olarak saklanir. */
    static class HamKutu {
        private Object icerik;
        void koy(Object o)  { this.icerik = o; }
        Object al()         { return icerik; }
    }

    /* Jenerik kap: T, kullanim aninda belirlenir. */
    static class Kutu<T> {
        private T icerik;
        void koy(T o)  { this.icerik = o; }
        T al()         { return icerik; }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Jenerik olmayan kap: tur bilgisi kaybolur ===");
        HamKutu ham = new HamKutu();
        ham.koy("Ayse Yilmaz");
        String ad = (String) ham.al();          // tur donusumu ZORUNLU
        System.out.println("  al() -> Object, elle cevrildi: " + ad);
        ham.koy(42);                            // derleyici itiraz etmez
        try {
            String yanlis = (String) ham.al();  // patlama CALISMA aninda
            System.out.println(yanlis);
        } catch (ClassCastException e) {
            String ileti = e.getMessage().split(" \\(")[0];
            System.out.println("  ! ClassCastException: " + ileti);
        }

        System.out.println("\n=== 2. Jenerik kap: hata derleme aninda yakalanir ===");
        Kutu<String> kutu = new Kutu<>();
        kutu.koy("Ayse Yilmaz");
        String guvenli = kutu.al();             // tur donusumu YOK
        System.out.println("  al() -> String, donusum gerekmedi: " + guvenli);
        System.out.println("  kutu.koy(42); yazsaydik DERLEME hatasi alirdik.");

        System.out.println("\n=== 3. Otomatik kutulama (autoboxing) ===");
        List<Integer> sayilar = new ArrayList<>();
        sayilar.add(10);          // int -> Integer  (kutulama)
        sayilar.add(20);
        sayilar.add(30);
        int ilk = sayilar.get(0); // Integer -> int  (kutu acma)
        System.out.println("  liste = " + sayilar + " , ilk + 5 = " + (ilk + 5));
        System.out.println("  Koleksiyonlar yalnizca NESNE tutar; int tutamaz.");

        System.out.println("\n=== 4. Tuzak: remove(int) ile remove(Object) ===");
        List<Integer> a = new ArrayList<>(List.of(10, 20, 30));
        List<Integer> b = new ArrayList<>(List.of(10, 20, 30));
        a.remove(1);                       // INDIS 1 -> 20 silinir
        b.remove(Integer.valueOf(10));     // DEGER 10 -> 10 silinir
        System.out.println("  remove(1)                  -> " + a);
        System.out.println("  remove(Integer.valueOf(10))-> " + b);

        System.out.println("\n=== 5. Tuzak: == ile equals ===");
        Integer x = 127, y = 127;          // -128..127 onbellekten gelir
        Integer p = 128, q = 128;          // onbellek disi: iki ayri nesne
        System.out.println("  127 == 127 ? " + (x == y) + "   127.equals(127) ? " + x.equals(y));
        System.out.println("  128 == 128 ? " + (p == q) + "   128.equals(128) ? " + p.equals(q));
        System.out.println("  Kural: sarmalayici turler her zaman equals ile karsilastirilir.");
    }
}
