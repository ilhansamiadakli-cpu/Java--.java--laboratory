/*
 * Nesne Yonelimli Programlama - Hafta 13
 * Ornek 9: Iterator, gelismis for ve ConcurrentModificationException
 *
 * Amac: Gelismis for dongusunun arka planda Iterator kullandigini,
 * bu yuzden gezinme sirasinda koleksiyonu degistirmenin neden
 * ConcurrentModificationException urettigini ve uc dogru cozumu
 * (Iterator.remove, removeIf, ayri liste) gostermek.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class IteratorDemo {

    static List<String> veri() {
        return new ArrayList<>(Arrays.asList(
                "ayse", "mehmet", "zeynep", "can", "elif", "murat"));
    }

    public static void main(String[] args) {
        System.out.println("Baslangic: " + veri());
        System.out.println();

        System.out.println("=== 1. Gelismis for = Iterator'un kisa yazimi ===");
        Iterator<String> it = veri().iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println("\n  (yukaridaki dongu ile for (String s : liste) aynidir)");

        System.out.println("\n=== 2. YANLIS: gezerken remove cagirmak ===");
        List<String> a = veri();
        try {
            for (String s : a) {
                if (s.startsWith("m")) {
                    a.remove(s);          // koleksiyon disaridan degisti
                }
            }
            System.out.println("  sonuc: " + a);
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("  ! ConcurrentModificationException yakalandi");
            System.out.println("  Iterator, koleksiyonun degisim sayacini izler;");
            System.out.println("  sayac beklenmedik bicimde artinca hemen durur.");
        }

        System.out.println("\n=== 3. DOGRU-1: Iterator.remove() ===");
        List<String> b = veri();
        Iterator<String> it2 = b.iterator();
        while (it2.hasNext()) {
            if (it2.next().startsWith("m")) {
                it2.remove();             // silme iterator uzerinden yapilir
            }
        }
        System.out.println("  sonuc: " + b);

        System.out.println("\n=== 4. DOGRU-2: removeIf(kosul) ===");
        List<String> c = veri();
        c.removeIf(s -> s.startsWith("m"));
        System.out.println("  sonuc: " + c);

        System.out.println("\n=== 5. DOGRU-3: kalanlari yeni listeye toplamak ===");
        List<String> d = veri();
        List<String> kalan = new ArrayList<>();
        for (String s : d) {
            if (!s.startsWith("m")) {
                kalan.add(s);
            }
        }
        System.out.println("  sonuc: " + kalan);

        System.out.println("\n=== 6. Degistirilemez liste (List.of) ===");
        List<String> sabit = List.of("ayse", "mehmet");
        try {
            sabit.add("yeni");
        } catch (UnsupportedOperationException e) {
            System.out.println("  ! UnsupportedOperationException");
            System.out.println("  List.of(...) DEGISTIRILEMEZ bir liste dondurur.");
            System.out.println("  Degistirmek icin: new ArrayList<>(List.of(...))");
        }

        System.out.println("\nOzet: gezerken silmek gerekiyorsa Iterator.remove");
        System.out.println("ya da removeIf kullanilir; dogrudan remove kullanilmaz.");
    }
}
