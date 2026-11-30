/*
 * Nesne Yonelimli Programlama - Hafta 10
 * Ders Ornegi 1: Hafta 09'daki Sekil hiyerarsisinin SOYUT surumu.
 *
 * Amac: Hafta 09'da Sekil sinifinin alan() ve cevre() govdeleri "return 0.0"
 *       yaziyordu. Bu, dogru olmayan ama derlenen bir yalanci varsayilandi:
 *         (a) new Sekil("bos") yazmak serbestti ve alani 0 olan anlamsiz bir
 *             nesne uretiyordu,
 *         (b) bir alt sinif alan() ezmeyi unutursa derleyici susuyor,
 *             program sessizce 0.0 dondururdu.
 *
 *       abstract sozcugu iki sorunu da kokunden cozer:
 *         - abstract class ORNEKLENEMEZ  -> (a) derleme hatasina donusur,
 *         - abstract metot GOVDESIZDIR   -> (b) derleme hatasina donusur.
 *
 *       Dikkat: soyut sinif YARIM bir siniftir, bos bir sinif degildir.
 *       Asagida ad alani, yapici, getAd() ve toString() TAMAMEN yazilmistir;
 *       yalnizca geometriye bagli iki metot alt siniflara birakilmistir.
 */
public abstract class Sekil {

    private final String ad;

    // Soyut sinifin da yapicisi vardir. Dogrudan cagrilamaz; yalnizca alt
    // sinif yapicisi super(...) ile cagirir.
    protected Sekil(String ad) {
        this.ad = ad;
    }

    public String getAd() {
        return ad;
    }

    // SOZLESME: govde yok, noktali virgul var. Her somut alt sinif bu iki
    // metodu yazmak ZORUNDADIR; yazmazsa derlenmez.
    public abstract double alan();

    public abstract double cevre();

    // Somut metot: soyut metotlari cagirabilir. Cagrildigi anda hangi alt
    // sinifin govdesine gidecegi calisma aninda belli olur (dinamik baglama).
    public String ozet() {
        return String.format("%-13s alan=%8.2f  cevre=%8.2f", ad, alan(), cevre());
    }

    @Override
    public String toString() {
        return ozet();
    }
}

class Daire extends Sekil {

    private final double yaricap;

    Daire(double yaricap) {
        super("Daire");
        this.yaricap = yaricap;
    }

    @Override
    public double alan() {
        return Math.PI * yaricap * yaricap;
    }

    @Override
    public double cevre() {
        return 2 * Math.PI * yaricap;
    }
}

class Kare extends Sekil {

    private final double kenar;

    Kare(double kenar) {
        super("Kare");
        this.kenar = kenar;
    }

    @Override
    public double alan() {
        return kenar * kenar;
    }

    @Override
    public double cevre() {
        return 4 * kenar;
    }
}

class Ucgen extends Sekil {

    private final double a;
    private final double b;
    private final double c;

    Ucgen(double a, double b, double c) {
        super("Ucgen");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double alan() {
        double u = cevre() / 2;                              // yari cevre
        return Math.sqrt(u * (u - a) * (u - b) * (u - c));   // Heron bagintisi
    }

    @Override
    public double cevre() {
        return a + b + c;
    }
}

/*
 * SOYUT ALT SINIF: Dortgen kendisi de soyuttur. cevre() hesabini bilir
 * (iki kenarin toplaminin iki kati) ama alan() hesabini bilmez; onu kendi
 * alt siniflarina birakir. Bir soyut sinif, mirasin ortasinda da durabilir.
 */
abstract class Dortgen extends Sekil {

    protected final double en;
    protected final double boy;

    protected Dortgen(String ad, double en, double boy) {
        super(ad);
        this.en = en;
        this.boy = boy;
    }

    @Override
    public double cevre() {
        return 2 * (en + boy);
    }
    // alan() BURADA DA govdesiz kalir; devralinan soyutluk surer.
}

class Dikdortgen extends Dortgen {

    Dikdortgen(double en, double boy) {
        super("Dikdortgen", en, boy);
    }

    @Override
    public double alan() {
        return en * boy;
    }
}

class Paralelkenar extends Dortgen {

    private final double yukseklik;

    Paralelkenar(double taban, double yan, double yukseklik) {
        super("Paralelkenar", taban, yan);
        this.yukseklik = yukseklik;
    }

    @Override
    public double alan() {
        return en * yukseklik;
    }
}
