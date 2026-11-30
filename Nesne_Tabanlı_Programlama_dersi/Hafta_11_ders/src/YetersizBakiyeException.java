/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 6a: DENETLENEN (checked) ozel istisna sinifi.
 *
 * Amac: Kutuphanenin hazir istisnalari bizim ALAN bilgimizi tasiyamaz.
 *       "Yetersiz bakiye" bir programlama hatasi degil, bankacilik alaninin
 *       ONGORULEBILIR bir is durumudur: cagiran taraf bunu duymali ve
 *       telafi etmelidir (uyari goster, islemi iptal et).
 *
 *       Bu yuzden Exception'dan turetiyoruz (RuntimeException'dan degil):
 *       boylece istisna DENETLENEN olur ve derleyici cagiran tarafi
 *       ya yakalamaya ya da throws ile bildirmeye ZORLAR.
 *
 *       Dikkat: istisna sinifi da bir siniftir. Alan ekleyebilir. Buradaki
 *       eksik alani, arayuz katmani kullanicinin ne kadar para yatirmasi
 *       gerektigini soylemek icin kullanir -- metin iletisini ayristirmadan.
 */
public class YetersizBakiyeException extends Exception {

    private final double bakiye;
    private final double istenen;

    public YetersizBakiyeException(double bakiye, double istenen) {
        // Ust sinifin yapicisi iletiyi saklar; getMessage() bunu dondurur.
        super(String.format("Yetersiz bakiye: bakiye=%.2f TL, istenen=%.2f TL, eksik=%.2f TL",
                            bakiye, istenen, istenen - bakiye));
        this.bakiye = bakiye;
        this.istenen = istenen;
    }

    public double getBakiye() {
        return bakiye;
    }

    public double getIstenen() {
        return istenen;
    }

    // Metin iletisini ayristirmaya gerek birakmayan, makine tarafindan
    // kullanilabilir bir bilgi.
    public double getEksik() {
        return istenen - bakiye;
    }
}
