/*
 * Nesne Yonelimli Programlama - Hafta 10
 * Ders Ornegi 10: Soyut sinif ve arayuz BIRLIKTE.
 *
 * Amac: "Soyut sinif mi arayuz mu?" sorusu cogu zaman yanlis sorudur;
 *       dogru yanit siklikla IKISI BIRDEN olur:
 *
 *         - ARAYUZ  -> "ne yapabilir" (yetenek). Miras agacindan bagimsizdir.
 *                      DisKaynakDanisman Personel degildir ama bordrolanabilir.
 *         - SOYUT SINIF -> "nedir" + ortak DURUM ve ortak GOVDE. Personel
 *                      sinifi ad, sicil, temelUcret alanlarini ve bunlarin
 *                      getter'larini bir kez yazar.
 *
 *       Kural: Once arayuzu tasarla (sozlesme), sonra tekrar eden govdeleri
 *       bir soyut TEMEL SINIFA topla. Kutuphanelerde bu desen cok yaygindir:
 *       Collection (arayuz) - AbstractCollection (soyut temel sinif) - ArrayList.
 */

interface Bordrolanabilir {
    double maasHesapla();

    default String bordroSatiri() {
        return String.format("%-22s maas=%9.2f", kimlik(), maasHesapla());
    }

    String kimlik();
}

interface Raporlanabilir {
    String rapor();
}

// SOYUT TEMEL SINIF: ortak DURUMU ve ortak GOVDEYI tasir.
abstract class Personel implements Bordrolanabilir, Raporlanabilir {

    private final String ad;
    private final String sicil;
    protected final double temelUcret;

    protected Personel(String ad, String sicil, double temelUcret) {
        this.ad = ad;
        this.sicil = sicil;
        this.temelUcret = temelUcret;
    }

    public String getAd() {
        return ad;
    }

    public String getSicil() {
        return sicil;
    }

    // Arayuzun soyut metodunu BURADA bir kez gerceklestiriyoruz.
    @Override
    public String kimlik() {
        return ad + " (" + sicil + ")";
    }

    // Ortak rapor iskeleti; degisen parcayi soyut metoda birakiyoruz.
    // Bu desenin adi "sablon metot"tur (Hafta 14).
    @Override
    public final String rapor() {
        return kimlik() + " | " + gorevOzeti() + " | maas=" +
               String.format("%.2f", maasHesapla());
    }

    protected abstract String gorevOzeti();

    // maasHesapla() BURADA yazilmadi -> Personel soyut kalir.
}

class Akademisyen extends Personel {

    private final int dersSaati;

    Akademisyen(String ad, String sicil, double temelUcret, int dersSaati) {
        super(ad, sicil, temelUcret);
        this.dersSaati = dersSaati;
    }

    @Override
    public double maasHesapla() {
        return temelUcret + dersSaati * 320.0;
    }

    @Override
    protected String gorevOzeti() {
        return "haftalik " + dersSaati + " saat ders";
    }
}

class IdariPersonel extends Personel {

    private final int mesaiSaati;

    IdariPersonel(String ad, String sicil, double temelUcret, int mesaiSaati) {
        super(ad, sicil, temelUcret);
        this.mesaiSaati = mesaiSaati;
    }

    @Override
    public double maasHesapla() {
        return temelUcret + mesaiSaati * 145.0;
    }

    @Override
    protected String gorevOzeti() {
        return mesaiSaati + " saat fazla mesai";
    }
}

/*
 * Bu sinif Personel DEGILDIR (kadrolu degil, sicili yok, ozluk dosyasi yok).
 * Ama bordroya girer. Miras agaci disinda kalip AYNI SOZLESMEYI ustlenmesi
 * yalnizca arayuz sayesinde mumkundur.
 */
class DisKaynakDanisman implements Bordrolanabilir {

    private final String firma;
    private final double gunlukUcret;
    private final int gun;

    DisKaynakDanisman(String firma, double gunlukUcret, int gun) {
        this.firma = firma;
        this.gunlukUcret = gunlukUcret;
        this.gun = gun;
    }

    @Override
    public String kimlik() {
        return firma + " (dis kaynak)";
    }

    @Override
    public double maasHesapla() {
        return gunlukUcret * gun;
    }
}

public class KatmanliTasarimDemo {

    public static void main(String[] args) {
        Personel[] kadro = {
            new Akademisyen("R. Benveniste", "AK-1042", 42000.0, 12),
            new IdariPersonel("B. Mumcu", "ID-2213", 31000.0, 18),
            new Akademisyen("S. Yilmaz", "AK-1077", 38500.0, 20)
        };

        System.out.println("=== 1) Soyut temel sinif: ortak govde tek yerde ===");
        for (Personel p : kadro) {
            System.out.println("  " + p.rapor());
        }

        System.out.println();
        System.out.println("=== 2) Arayuz turu daha GENIS bir kume yakalar ===");
        Bordrolanabilir[] bordro = {
            kadro[0], kadro[1], kadro[2],
            new DisKaynakDanisman("Karadeniz Yazilim", 4800.0, 9)
        };
        double toplam = 0.0;
        for (Bordrolanabilir b : bordro) {
            System.out.println("  " + b.bordroSatiri());
            toplam += b.maasHesapla();
        }
        System.out.println(String.format("  %-22s      %9.2f", "TOPLAM", toplam));
        System.out.println("  Son satirdaki danisman bir Personel DEGIL.");
        System.out.println("  Personel[] dizisine giremezdi; Bordrolanabilir[]'e girdi.");

        System.out.println();
        System.out.println("=== 3) Yetenek sorgusu ===");
        for (Bordrolanabilir b : bordro) {
            System.out.println(String.format("  %-22s raporlanabilir mi? %s",
                    b.kimlik(), (b instanceof Raporlanabilir) ? "evet" : "hayir"));
        }

        System.out.println();
        System.out.println("=== 4) final sablon metot ===");
        System.out.println("  rapor() final: alt siniflar rapor BICIMINI degil,");
        System.out.println("  yalnizca gorevOzeti() PARCASINI degistirebilir.");
        System.out.println("  " + kadro[0].rapor());
    }
}
