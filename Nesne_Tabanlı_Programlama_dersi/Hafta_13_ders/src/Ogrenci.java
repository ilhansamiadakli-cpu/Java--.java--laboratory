/*
 * Nesne Yonelimli Programlama - Hafta 13
 * Ornek 0: Koleksiyonlarda saklanacak model sinifi
 *
 * Amac: Bu haftanin butun orneklerinde ayni model kullanilir.
 * Sinif Hafta 12'deki surumun uzerine iki yetenek ekler:
 *   (1) Comparable gerceklemesi  -> dogal siralama (numaraya gore)
 *   (2) equals/hashCode ciftinin dogru yazimi -> Set ve Map anahtari olabilme
 * Ikisi de koleksiyonlarin calismasi icin zorunludur.
 */
import java.util.Objects;

public class Ogrenci implements Comparable<Ogrenci> {

    private final int numara;
    private final String ad;
    private final String bolum;
    private final double ortalama;

    public Ogrenci(int numara, String ad, String bolum, double ortalama) {
        this.numara = numara;
        this.ad = ad;
        this.bolum = bolum;
        this.ortalama = ortalama;
    }

    public int getNumara()      { return numara; }
    public String getAd()       { return ad; }
    public String getBolum()    { return bolum; }
    public double getOrtalama() { return ortalama; }

    /* Dogal siralama olcutu: ogrenci numarasi.
     * Sinifin "varsayilan" sirasidir; Collections.sort ve TreeSet bunu kullanir. */
    @Override
    public int compareTo(Ogrenci o) {
        return Integer.compare(this.numara, o.numara);
    }

    /* Kimlik olcutu: ogrenci numarasi.
     * Iki nesne ayni numaraya sahipse AYNI ogrencidir. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ogrenci d = (Ogrenci) o;
        return numara == d.numara;
    }

    /* hashCode, equals ile AYNI alandan uretilir. Sozlesme budur. */
    @Override
    public int hashCode() {
        return Objects.hash(numara);
    }

    @Override
    public String toString() {
        return String.format("%d %-14s %-10s %.2f", numara, ad, bolum, ortalama);
    }
}
