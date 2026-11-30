/*
 * Nesne Yonelimli Programlama - Hafta 10
 * Ders Ornegi 6: Hafta 09'daki Odeme SINIFININ arayuze donusturulmesi.
 *
 * Amac: Hafta 09'da Odeme bir SINIFTI. tutar alanini ve ortak toString()
 *       govdesini tasidigi icin bu makuldu. Ama bir sorun vardi:
 *       KrediKarti sinifi bankanin verdigi hazir BankaIslemi sinifindan da
 *       turemek isteseydi YAPAMAZDI - Java tek sinif mirasina izin verir.
 *
 *       Cozum: "ne yapabildigi"ni arayuze, "nasil yaptigi"ni sinifa tasimak.
 *       Odeme artik bir SOZLESMEDIR. Herhangi bir sinif, hangi sinifi
 *       extends ederse etsin, bu sozlesmeyi ustlenebilir.
 *
 *       Karar olcutu: ortak DURUM (alan) paylasiliyorsa soyut sinif,
 *       ortak YETENEK paylasiliyorsa arayuz.
 */
public interface Odeme {

    // Sozlesmenin cekirdegi: iki soyut metot.
    double tutar();

    double komisyon();

    // Turetilmis davranis: her gerceklestirme icin ayni oldugu icin default.
    default double odenecek() {
        return tutar() + komisyon();
    }

    default String onayMesaji() {
        return "Odeme alindi.";
    }

    default String satir(String aciklama) {
        return String.format("%-14s tutar=%8.2f  komisyon=%6.2f  odenecek=%8.2f",
                             aciklama, tutar(), komisyon(), odenecek());
    }

    // Arayuzun kendi yardimcisi: gerceklestirmelere miras kalmaz.
    static double toplam(Odeme[] odemeler) {
        double t = 0.0;
        for (Odeme o : odemeler) {
            t += o.odenecek();
        }
        return t;
    }

    double KOMISYON_TAVANI = 500.0;    // ortuk public static final
}

class KrediKarti implements Odeme {

    private final double tutar;
    private final int taksit;

    KrediKarti(double tutar, int taksit) {
        this.tutar = tutar;
        this.taksit = taksit;
    }

    @Override
    public double tutar() {
        return tutar;
    }

    @Override
    public double komisyon() {
        return Math.min(tutar * 0.015 * taksit, KOMISYON_TAVANI);
    }

    @Override
    public String onayMesaji() {           // default'u ezer
        return "Karttan " + taksit + " taksit cekildi.";
    }

    @Override
    public String toString() {
        return satir("Kredi karti");
    }
}

class Havale implements Odeme {

    private final double tutar;

    Havale(double tutar) {
        this.tutar = tutar;
    }

    @Override
    public double tutar() {
        return tutar;
    }

    @Override
    public double komisyon() {
        return tutar > 5000 ? 0.0 : 12.50;
    }

    @Override
    public String onayMesaji() {
        return "Havale dekontu bekleniyor.";
    }

    @Override
    public String toString() {
        return satir("Havale/EFT");
    }
}

/*
 * Bu sinif, arayuzun getirdigi ozgurlugu gosterir: KapidaOdeme baska bir
 * sinifi (KuryeIslemi) extends ederken AYNI ANDA Odeme sozlesmesini de
 * ustlenebiliyor. Odeme bir SINIF olsaydi bu imkansizdi.
 */
class KuryeIslemi {

    protected final String bolge;

    KuryeIslemi(String bolge) {
        this.bolge = bolge;
    }

    public String teslimatNotu() {
        return "Kurye bolgesi: " + bolge;
    }
}

class KapidaOdeme extends KuryeIslemi implements Odeme {

    private final double tutar;

    KapidaOdeme(double tutar, String bolge) {
        super(bolge);
        this.tutar = tutar;
    }

    @Override
    public double tutar() {
        return tutar;
    }

    @Override
    public double komisyon() {
        return 29.90;
    }

    @Override
    public String onayMesaji() {
        return "Tutar kuryeye odenecek. " + teslimatNotu();
    }

    @Override
    public String toString() {
        return satir("Kapida odeme");
    }
}
