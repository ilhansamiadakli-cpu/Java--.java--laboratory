/*
 * Nesne Yonelimli Programlama - Hafta 10
 * Ders Ornegi 8: Hazir arayuzleri gerceklestirmek - Comparable ve Comparator.
 *
 * Amac: Arayuzler yalnizca bizim yazdiklarimiz degildir. Java kutuphanesi
 *       bastan asagi arayuzler uzerine kuruludur. Comparable gerceklestiren
 *       bir sinifin nesneleri Arrays.sort ile HICBIR EK KOD YAZMADAN
 *       siralanabilir; cunku Arrays.sort somut turleri degil, SOZLESMEYI
 *       tanir.
 *
 *       Comparable  : "dogal sira" - sinifin KENDI icinde tanimlanir, tektir.
 *       Comparator  : "alternatif sira" - DISARIDA tanimlanir, sinirsizdir.
 */
import java.util.Arrays;
import java.util.Comparator;

class Ogrenci implements Comparable<Ogrenci> {

    private final String ad;
    private final int numara;
    private final double ortalama;

    Ogrenci(String ad, int numara, double ortalama) {
        this.ad = ad;
        this.numara = numara;
        this.ortalama = ortalama;
    }

    public String getAd() {
        return ad;
    }

    public int getNumara() {
        return numara;
    }

    public double getOrtalama() {
        return ortalama;
    }

    // SOZLESME: negatif -> bu nesne once, 0 -> esit, pozitif -> oteki once.
    // Dogal sirayi numaraya gore tanimliyoruz.
    @Override
    public int compareTo(Ogrenci o) {
        return Integer.compare(this.numara, o.numara);
    }

    @Override
    public String toString() {
        return String.format("%-9s #%d  ort=%.2f", ad, numara, ortalama);
    }
}

public class ComparableDemo {

    public static void main(String[] args) {
        Ogrenci[] liste = {
            new Ogrenci("Zeynep", 412, 3.10),
            new Ogrenci("Ahmet",  105, 2.45),
            new Ogrenci("Merve",  308, 3.72),
            new Ogrenci("Burak",  207, 2.45),
            new Ogrenci("Elif",   150, 3.72)
        };

        System.out.println("=== 1) Baslangic sirasi ===");
        yazdir(liste);

        System.out.println();
        System.out.println("=== 2) Arrays.sort: DOGAL sira (compareTo) ===");
        Ogrenci[] a = liste.clone();
        Arrays.sort(a);
        yazdir(a);
        System.out.println("  Arrays.sort Ogrenci sinifini TANIMIYOR;");
        System.out.println("  yalnizca Comparable sozlesmesini tanidi.");

        System.out.println();
        System.out.println("=== 3) Comparator: ortalamaya gore azalan ===");
        Ogrenci[] b = liste.clone();
        Arrays.sort(b, new OrtalamaKarsilastirici());
        yazdir(b);

        System.out.println();
        System.out.println("=== 4) Comparator: ada gore artan (lambda) ===");
        Ogrenci[] c = liste.clone();
        Arrays.sort(c, (x, y) -> x.getAd().compareTo(y.getAd()));
        yazdir(c);

        System.out.println();
        System.out.println("=== 5) Zincirlenmis olcut: ortalama, sonra ad ===");
        Ogrenci[] d = liste.clone();
        Arrays.sort(d, Comparator.comparingDouble(Ogrenci::getOrtalama)
                                 .reversed()
                                 .thenComparing(Ogrenci::getAd));
        yazdir(d);
        System.out.println("  Ayni ortalamaya sahip ogrenciler ada gore dizildi.");

        System.out.println();
        System.out.println("=== 6) compareTo dogrudan cagrilirsa ===");
        System.out.println("  liste[0].compareTo(liste[1]) = "
                           + liste[0].compareTo(liste[1]) + "  (412 > 105)");
        System.out.println("  liste[1].compareTo(liste[0]) = "
                           + liste[1].compareTo(liste[0]) + "  (105 < 412)");
        System.out.println("  liste[0].compareTo(liste[0]) = "
                           + liste[0].compareTo(liste[0]) + "  (esit)");
    }

    static void yazdir(Ogrenci[] dizi) {
        for (Ogrenci o : dizi) {
            System.out.println("  " + o);
        }
    }
}

// Comparator'in klasik (isimli sinif) gerceklestirmesi.
class OrtalamaKarsilastirici implements Comparator<Ogrenci> {

    @Override
    public int compare(Ogrenci x, Ogrenci y) {
        return Double.compare(y.getOrtalama(), x.getOrtalama());   // azalan
    }
}
