/*
 * Nesne Yonelimli Programlama - Hafta 13
 * Ornek 8: Comparable ile dogal siralama, Comparator ile olcut secme
 *
 * Amac: Bir sinifin TEK bir dogal sirasi (Comparable) olabilecegini,
 * buna karsilik istenildigi kadar disaridan olcut (Comparator)
 * tanimlanabilecegini gostermek. Comparator.comparing / thenComparing
 * / reversed zincirinin okunabilirligi vurgulanir.
 *
 * Bu ornek Hafta 10'daki Comparable arayuzunun uzerine kurulur:
 * orada arayuzu tanimistik, burada koleksiyonlarla kullaniyoruz.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SiralamaOrnegi {

    static List<Ogrenci> veri() {
        List<Ogrenci> l = new ArrayList<>();
        l.add(new Ogrenci(103, "Zeynep Kaya", "Elektrik", 2.90));
        l.add(new Ogrenci(101, "Ayse Yilmaz", "Yazilim", 3.42));
        l.add(new Ogrenci(105, "Elif Sahin", "Elektrik", 2.10));
        l.add(new Ogrenci(102, "Mehmet Demir", "Yazilim", 3.42));
        l.add(new Ogrenci(104, "Can Ozturk", "Yazilim", 3.05));
        return l;
    }

    static void yazdir(String baslik, List<Ogrenci> l) {
        System.out.println(baslik);
        for (Ogrenci o : l) {
            System.out.println("    " + o);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        yazdir("=== 0. Ekleme sirasi ===", veri());

        List<Ogrenci> l1 = veri();
        Collections.sort(l1);                    // Comparable kullanilir
        yazdir("=== 1. Dogal siralama (Comparable: numara) ===", l1);

        List<Ogrenci> l2 = veri();
        l2.sort(Comparator.comparing(Ogrenci::getAd));
        yazdir("=== 2. Ada gore (Comparator.comparing) ===", l2);

        List<Ogrenci> l3 = veri();
        l3.sort(Comparator.comparingDouble(Ogrenci::getOrtalama).reversed());
        yazdir("=== 3. Ortalamaya gore AZALAN (reversed) ===", l3);

        List<Ogrenci> l4 = veri();
        l4.sort(Comparator.comparing(Ogrenci::getBolum)
                          .thenComparing(Comparator.comparingDouble(
                                  Ogrenci::getOrtalama).reversed())
                          .thenComparing(Ogrenci::getAd));
        yazdir("=== 4. Bolum, sonra ortalama (azalan), sonra ad ===", l4);

        System.out.println("=== 5. Iki esit ortalama nasil siralandi? ===");
        System.out.println("  101 Ayse ve 102 Mehmet ayni ortalamaya (3.42) sahip.");
        System.out.println("  4. siralamada once Ayse geldi: thenComparing(getAd)");
        System.out.println("  olcutu esitligi ada gore cozdu.");

        System.out.println("\n=== 6. Kararlilik (stable sort) ===");
        List<Ogrenci> l5 = veri();
        l5.sort(Comparator.comparing(Ogrenci::getBolum));
        System.out.println("  Yalnizca bolume gore siralandiginda,");
        System.out.println("  ayni bolumdekiler ILK sirasini korur:");
        for (Ogrenci o : l5) {
            System.out.println("    " + o);
        }

        System.out.println("\n=== 7. Collections yardimci metotlari ===");
        List<Ogrenci> l6 = veri();
        System.out.println("  max (dogal sira) = " + Collections.max(l6));
        System.out.println("  min (dogal sira) = " + Collections.min(l6));
        System.out.println("  en yuksek ortalama = "
                + Collections.max(l6, Comparator.comparingDouble(Ogrenci::getOrtalama)));
        Collections.reverse(l6);
        System.out.println("  reverse sonrasi ilk = " + l6.get(0));
    }
}
