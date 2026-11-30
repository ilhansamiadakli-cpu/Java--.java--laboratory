/*
 * Nesne Yonelimli Programlama - Hafta 10
 * Ders Ornegi 4: Arayuz gerceklestirme ve COKLU gerceklestirme.
 *
 * Amac: Bir sinif yalnizca TEK bir sinifi extends edebilir (Hafta 07, elmas
 *       problemi) ama ISTEDIGI KADAR arayuzu implements edebilir. Java'nin
 *       coklu miras yasagina getirdigi guvenli cozum budur: arayuzler durum
 *       (alan) tasimadigi icin "hangi kopya" sorusu hic dogmaz.
 */

interface Olceklenebilir {
    void olcekle(double kat);

    default String olcekBilgisi() {
        return "olceklenebilir";
    }
}

interface Yazdirilabilir {
    String yazdirmaBicimi();
}

// TEK sinif mirasi + UC arayuz gerceklestirmesi bir arada.
class CizgiKutu implements Cizilebilir, Olceklenebilir, Yazdirilabilir {

    private int genislik;
    private int yukseklik;

    CizgiKutu(int genislik, int yukseklik) {
        if (!Cizilebilir.gecerliGenislik(genislik)) {   // arayuzun static metodu
            throw new IllegalArgumentException("Genislik 1-40 arasinda olmali.");
        }
        this.genislik = genislik;
        this.yukseklik = yukseklik;
    }

    @Override
    public String ciz(String karakter) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < yukseklik; i++) {
            sb.append(karakter.repeat(genislik));
            if (i < yukseklik - 1) {
                sb.append(" / ");
            }
        }
        return sb.toString();
    }

    @Override
    public int genislik() {
        return genislik;
    }

    @Override
    public String etiket() {            // default metodu EZIYORUZ
        return "kutu";
    }

    @Override
    public void olcekle(double kat) {
        genislik = (int) Math.round(genislik * kat);
        yukseklik = (int) Math.round(yukseklik * kat);
    }

    @Override
    public String yazdirmaBicimi() {
        return "TXT " + genislik + "x" + yukseklik;
    }
}

class CizgiSerit implements Cizilebilir {

    private final int uzunluk;

    CizgiSerit(int uzunluk) {
        this.uzunluk = uzunluk;
    }

    @Override
    public String ciz(String karakter) {
        return karakter.repeat(uzunluk);
    }

    @Override
    public int genislik() {
        return uzunluk;
    }
    // etiket() EZILMEDI -> arayuzdeki default govde kullanilir.
}

public class ArayuzDemo {

    public static void main(String[] args) {
        System.out.println("=== 1) Soyut metodun gerceklestirilmesi ===");
        Cizilebilir serit = new CizgiSerit(12);
        System.out.println("  serit.ciz(\"#\") = " + serit.ciz("#"));

        System.out.println();
        System.out.println("=== 2) default metot: yazmadan kullanmak ===");
        System.out.println("  serit.ciz()          = " + serit.ciz());
        System.out.println("  serit.etiketliCiz()  = " + serit.etiketliCiz());
        System.out.println("  (etiket() ezilmedi -> arayuzun govdesi calisti)");

        System.out.println();
        System.out.println("=== 3) default metodun ezilmesi ===");
        Cizilebilir kutu = new CizgiKutu(6, 2);
        System.out.println("  kutu.etiketliCiz()   = " + kutu.etiketliCiz());
        System.out.println("  (etiket() ezildi -> CizgiKutu'nun govdesi calisti)");

        System.out.println();
        System.out.println("=== 4) Arayuzun static metotlari ===");
        System.out.println("  Cizilebilir.gecerliGenislik(6)  = "
                           + Cizilebilir.gecerliGenislik(6));
        System.out.println("  Cizilebilir.gecerliGenislik(99) = "
                           + Cizilebilir.gecerliGenislik(99));
        System.out.println("  Cizilebilir.cerceve(6)          = "
                           + Cizilebilir.cerceve(6));
        System.out.println("  Sabit VARSAYILAN_KARAKTER       = "
                           + Cizilebilir.VARSAYILAN_KARAKTER);

        System.out.println();
        System.out.println("=== 5) Ayni nesne, UC farkli arayuz referansi ===");
        CizgiKutu k = new CizgiKutu(4, 2);
        Cizilebilir   c = k;    // cizim yetenegi gorunur
        Olceklenebilir o = k;   // olcekleme yetenegi gorunur
        Yazdirilabilir y = k;   // yazdirma yetenegi gorunur
        System.out.println("  c.ciz()             = " + c.ciz());
        o.olcekle(2.0);
        System.out.println("  o.olcekle(2.0) sonrasi c.ciz() = " + c.ciz());
        System.out.println("  y.yazdirmaBicimi()  = " + y.yazdirmaBicimi());
        System.out.println("  Her referans nesnenin YALNIZCA bir yuzunu gosterir.");

        System.out.println();
        System.out.println("=== 6) Arayuz turunde dizi ===");
        Cizilebilir[] cizimler = { new CizgiSerit(8), new CizgiKutu(3, 3),
                                   new CizgiSerit(4) };
        for (Cizilebilir x : cizimler) {
            System.out.println("  " + x.etiketliCiz());
        }

        System.out.println();
        System.out.println("=== 7) instanceof ile yetenek sorgusu ===");
        for (Cizilebilir x : cizimler) {
            String ek = (x instanceof Olceklenebilir) ? "olceklenebilir"
                                                      : "olceklenemez";
            System.out.println("  " + x.etiket() + " -> " + ek);
        }
    }
}
