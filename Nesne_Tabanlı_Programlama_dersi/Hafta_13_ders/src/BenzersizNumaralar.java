/*
 * Nesne Yonelimli Programlama - Hafta 13
 * Ornek 7: Set ile tekillestirme ve equals/hashCode sozlesmesi
 *
 * Amac: Iki soruyu birlikte yanitlamak:
 *   (1) Tekrarli veriyi nasil tekillestiririz? -> Set
 *   (2) Set "ayni" olani nasil anlar?          -> equals + hashCode
 * Ikinci soru bu haftanin en kritik noktasidir: hashCode ezilmezse
 * HashSet ayni kaydi iki kez saklar ve hicbir hata mesaji vermez.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class BenzersizNumaralar {

    /* Sozlesmeyi CIGNEYEN sinif: equals var, hashCode yok. */
    static class BozukKayit {
        final int no;
        BozukKayit(int no) { this.no = no; }
        @Override public boolean equals(Object o) {
            return o instanceof BozukKayit && ((BozukKayit) o).no == this.no;
        }
        @Override public String toString() { return "Bozuk#" + no; }
    }

    /* Sozlesmeye UYAN sinif: ikisi de ayni alandan uretiliyor. */
    static class DogruKayit {
        final int no;
        DogruKayit(int no) { this.no = no; }
        @Override public boolean equals(Object o) {
            return o instanceof DogruKayit && ((DogruKayit) o).no == this.no;
        }
        @Override public int hashCode() { return Integer.hashCode(no); }
        @Override public String toString() { return "Dogru#" + no; }
    }

    public static void main(String[] args) {
        List<Integer> ham = new ArrayList<>(Arrays.asList(
                105, 101, 103, 101, 107, 105, 102, 103, 101));
        System.out.println("Ham veri (9 kayit): " + ham);
        System.out.println();

        System.out.println("=== Uc Set gerceklemesi, ayni veri ===");
        Set<Integer> hs = new HashSet<>(ham);
        Set<Integer> lhs = new LinkedHashSet<>(ham);
        Set<Integer> ts = new TreeSet<>(ham);
        System.out.println("  HashSet       : " + hs + "   (sira yok)");
        System.out.println("  LinkedHashSet : " + lhs + "   (ekleme sirasi)");
        System.out.println("  TreeSet       : " + ts + "   (artan sira)");
        System.out.println("  9 kayit -> " + hs.size() + " benzersiz deger");

        System.out.println("\n=== Set islemleri: kesisim, birlesim, fark ===");
        Set<Integer> yazilim = new TreeSet<>(Arrays.asList(101, 102, 104, 105));
        Set<Integer> burslu = new TreeSet<>(Arrays.asList(102, 105, 107));
        Set<Integer> kesisim = new TreeSet<>(yazilim);
        kesisim.retainAll(burslu);
        Set<Integer> birlesim = new TreeSet<>(yazilim);
        birlesim.addAll(burslu);
        Set<Integer> fark = new TreeSet<>(yazilim);
        fark.removeAll(burslu);
        System.out.println("  yazilim         = " + yazilim);
        System.out.println("  burslu          = " + burslu);
        System.out.println("  kesisim (both)  = " + kesisim);
        System.out.println("  birlesim        = " + birlesim);
        System.out.println("  fark (yaz-burs) = " + fark);

        System.out.println("\n=== add() eklemeyi reddederse false doner ===");
        Set<Integer> s = new TreeSet<>();
        System.out.println("  add(101) = " + s.add(101));
        System.out.println("  add(101) = " + s.add(101) + "   <- ikinci kez eklenmedi");

        System.out.println("\n=== SOZLESME DENEYI: hashCode ezilmezse ne olur? ===");
        Set<BozukKayit> bozuk = new HashSet<>();
        bozuk.add(new BozukKayit(101));
        bozuk.add(new BozukKayit(101));
        bozuk.add(new BozukKayit(101));
        System.out.println("  Ayni degerden 3 nesne eklendi.");
        System.out.println("  BozukKayit  -> size = " + bozuk.size() + "  (beklenen 1)");
        System.out.println("  contains(new BozukKayit(101)) = "
                + bozuk.contains(new BozukKayit(101)));

        Set<DogruKayit> dogru = new HashSet<>();
        dogru.add(new DogruKayit(101));
        dogru.add(new DogruKayit(101));
        dogru.add(new DogruKayit(101));
        System.out.println("  DogruKayit  -> size = " + dogru.size() + "  (beklenen 1)");
        System.out.println("  contains(new DogruKayit(101)) = "
                + dogru.contains(new DogruKayit(101)));

        System.out.println("\n=== Neden? ===");
        BozukKayit b1 = new BozukKayit(101), b2 = new BozukKayit(101);
        DogruKayit d1 = new DogruKayit(101), d2 = new DogruKayit(101);
        System.out.println("  b1.equals(b2) = " + b1.equals(b2)
                + " ama hashCode esit mi? " + (b1.hashCode() == b2.hashCode()));
        System.out.println("  d1.equals(d2) = " + d1.equals(d2)
                + " ve hashCode esit mi? " + (d1.hashCode() == d2.hashCode()));
        System.out.println("  HashSet once hashCode'a bakip KOVAYI bulur.");
        System.out.println("  Kovalar farkliysa equals hic cagrilmaz.");
        System.out.println("  KURAL: equals'i ezen hashCode'u da ezmek ZORUNDADIR.");
    }
}
