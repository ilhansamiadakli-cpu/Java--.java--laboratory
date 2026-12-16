/*
 * Nesne Yonelimli Programlama - Hafta 12
 * Ornek 5a: CSV satirindan kurulan model sinifi
 *
 * Amac: Dosyadaki duz metnin nesneye donusme noktasini tek bir yerde
 * toplamak. ayristir() bir fabrika metodudur (Hafta 05, Bolum 6);
 * csvSatiri() ise tersi yonde calisan bicimleyicidir.
 */
public class Ogrenci {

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

    /** "123;Ayse Yilmaz;Yazilim;3.42" bicimindeki satiri nesneye cevirir. */
    public static Ogrenci ayristir(String satir) {
        String[] p = satir.split(";");
        if (p.length != 4) {
            throw new IllegalArgumentException(
                    "4 alan bekleniyordu, " + p.length + " alan bulundu: " + satir);
        }
        int no = Integer.parseInt(p[0].trim());
        double ort = Double.parseDouble(p[3].trim());
        return new Ogrenci(no, p[1].trim(), p[2].trim(), ort);
    }

    /** Nesneyi yeniden CSV satirina cevirir (ayristir'in tersi). */
    public String csvSatiri() {
        return numara + ";" + ad + ";" + bolum + ";" + ortalama;
    }

    public int getNumara()      { return numara; }
    public String getAd()       { return ad; }
    public String getBolum()    { return bolum; }
    public double getOrtalama() { return ortalama; }

    public boolean gecerMi() { return ortalama >= 2.00; }

    @Override
    public String toString() {
        return String.format("%d %-14s %-10s %.2f", numara, ad, bolum, ortalama);
    }
}
