/*
 * Nesne Yonelimli Programlama - Hafta 10
 * Ders Ornegi 2: Soyut sinifin dort davranisinin gosterimi.
 *
 * Amac: (1) Soyut sinif ornekleneMEZ ama REFERANS TURU olabilir.
 *       (2) Soyut metot alt sinifta yazilmak zorundadir.
 *       (3) Soyut sinif somut metot, alan, yapici ve final metot barindirabilir.
 *       (4) Soyut sinif mirasin ortasinda da durabilir (Dortgen).
 */
public class SoyutSekilDemo {

    public static void main(String[] args) {
        System.out.println("=== 1) Soyut sinif ORNEKLENEMEZ ===");
        // Asagidaki satirin yorumu kaldirilirsa derleyici su hatayi verir:
        //   Cannot instantiate the type Sekil
        // Sekil s = new Sekil("bos");
        System.out.println("new Sekil(\"bos\")  -> DERLENMEZ");
        System.out.println("  Hafta 09'da bu satir derleniyor ve alani 0 olan");
        System.out.println("  anlamsiz bir nesne uretiyordu. Artik derleyici engelliyor.");

        System.out.println();
        System.out.println("=== 2) Soyut sinif REFERANS TURU olabilir ===");
        Sekil s = new Daire(3.0);          // referans soyut, nesne somut
        System.out.println("Sekil s = new Daire(3.0);");
        System.out.println("  s.getAd()  = " + s.getAd());
        System.out.println("  s.alan()   = " + String.format("%.4f", s.alan()));
        System.out.println("  statik tur = Sekil, dinamik tur = Daire");

        System.out.println();
        System.out.println("=== 3) Cok bicimli dizi: tur adi hic gecmiyor ===");
        Sekil[] sekiller = {
            new Daire(2.0),
            new Kare(4.0),
            new Ucgen(3.0, 4.0, 5.0),
            new Dikdortgen(3.0, 7.0),
            new Paralelkenar(5.0, 4.0, 3.2)
        };
        double toplam = 0.0;
        for (Sekil x : sekiller) {
            System.out.println("  " + x);
            toplam += x.alan();
        }
        System.out.println(String.format("  %-13s alan=%8.2f", "TOPLAM", toplam));

        System.out.println();
        System.out.println("=== 4) En genis sekli bulan metot ===");
        System.out.println("  En genis: " + enGenis(sekiller).getAd());
        System.out.println("  Bu metot Daire, Kare, Ucgen adlarini BILMIYOR.");

        System.out.println();
        System.out.println("=== 5) Soyut sinif mirasin ortasinda ===");
        System.out.println("  Dortgen soyuttur: cevre()'yi bilir, alan()'i bilmez.");
        Sekil d = new Dikdortgen(3.0, 7.0);
        System.out.println("  Dikdortgen cevre (Dortgen'den devralindi) = " + d.cevre());
        System.out.println("  Dikdortgen alan  (Dikdortgen yazdi)       = " + d.alan());
    }

    // Parametre de donus turu de SOYUT siniftir. Yeni bir sekil turu
    // eklendiginde bu metot degismez.
    static Sekil enGenis(Sekil[] dizi) {
        Sekil enIyi = dizi[0];
        for (Sekil x : dizi) {
            if (x.alan() > enIyi.alan()) {
                enIyi = x;
            }
        }
        return enIyi;
    }
}
