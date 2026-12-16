/*
 * Nesne Yonelimli Programlama - Hafta 13
 * Ornek 2: ArrayList ile ayni isin dortte bir kodla yapilmasi
 *
 * Amac: DiziSinirlari.java'daki uc sorunun ArrayList tarafindan
 * nasil ortadan kaldirildigini gostermek. Ayrica List arayuzunun
 * temel metotlarini (add, get, set, remove, size, contains, indexOf,
 * isEmpty, clear) tek bir akista tanitmak.
 *
 * Dikkat: degisken tipi ARAYUZ (List), nesne tipi GERCEKLEME
 * (ArrayList) olarak yazilmistir - Hafta 10, "arayuze programla".
 */
import java.util.ArrayList;
import java.util.List;

public class OgrenciListesi {

    static void yazdir(String baslik, List<Ogrenci> liste) {
        System.out.println(baslik + "  (size = " + liste.size() + ")");
        for (int i = 0; i < liste.size(); i++) {
            System.out.println("    [" + i + "] " + liste.get(i));
        }
    }

    public static void main(String[] args) {
        List<Ogrenci> liste = new ArrayList<>();   // boyut verilmez

        System.out.println("=== add: sona ekleme ===");
        liste.add(new Ogrenci(101, "Ayse Yilmaz", "Yazilim", 3.42));
        liste.add(new Ogrenci(102, "Mehmet Demir", "Yazilim", 1.85));
        liste.add(new Ogrenci(103, "Zeynep Kaya", "Elektrik", 2.90));
        liste.add(new Ogrenci(104, "Can Ozturk", "Yazilim", 3.05));
        liste.add(new Ogrenci(105, "Elif Sahin", "Elektrik", 2.10));
        yazdir("Baslangic listesi:", liste);

        System.out.println("\n=== add(indis, oge): araya ekleme ===");
        liste.add(2, new Ogrenci(199, "Deniz Ak", "Yazilim", 3.90));
        yazdir("199 numara 2. siraya girdi:", liste);

        System.out.println("\n=== remove(indis): silme ===");
        Ogrenci silinen = liste.remove(2);
        System.out.println("  silinen: " + silinen);
        System.out.println("  yeni size = " + liste.size() + "  (kaydirmayi ArrayList yapti)");

        System.out.println("\n=== set(indis, oge): degistirme ===");
        Ogrenci eski = liste.set(1, new Ogrenci(102, "Mehmet Demir", "Yazilim", 2.35));
        System.out.println("  eski: " + eski);
        System.out.println("  yeni: " + liste.get(1));

        System.out.println("\n=== contains / indexOf: arama ===");
        Ogrenci aranan = new Ogrenci(103, "farkli ad", "farkli bolum", 0.0);
        System.out.println("  contains(103 numarali) = " + liste.contains(aranan));
        System.out.println("  indexOf(103 numarali)  = " + liste.indexOf(aranan));
        System.out.println("  (arama equals ile yapilir; yalnizca numara karsilastirilir)");

        System.out.println("\n=== gelismis for ile gezinme ===");
        double toplam = 0;
        for (Ogrenci o : liste) {
            toplam += o.getOrtalama();
        }
        System.out.printf("  ortalamalarin ortalamasi = %.3f%n", toplam / liste.size());

        System.out.println("\n=== removeIf: kosula gore toplu silme ===");
        System.out.println("  kosul: ortalama < 2.50");
        boolean degisti = liste.removeIf(o -> o.getOrtalama() < 2.50);
        System.out.println("  liste degisti mi? " + degisti);
        yazdir("2.50 altindakiler silindi:", liste);

        System.out.println("\n=== isEmpty / clear ===");
        System.out.println("  isEmpty() = " + liste.isEmpty());
        liste.clear();
        System.out.println("  clear() sonrasi size = " + liste.size()
                + " , isEmpty() = " + liste.isEmpty());
    }
}
