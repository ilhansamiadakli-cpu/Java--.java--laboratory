/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 7: throw ve throws'un birlikte kullanimi.
 *
 * Amac: Hafta 04'te kapsulleme ile "gecersiz duruma dusmeyi" onlemistik ama
 *       setter'lar hatayi yalnizca EKRANA YAZIYORDU. Bir kutuphane sinifi
 *       ekrana yazmamalidir; ne yapilacagina cagiran katman karar verir.
 *       Dogru arac istisnadir.
 *
 *   throw  : bir istisna NESNESI firlatir           (calisma zamani eylemi)
 *   throws : metodun hangi DENETLENEN istisnayi     (imza bildirimi;
 *            firlatabilecegini bildirir              derleyici icin sozlesme)
 *
 * Denetlenmeyen istisnalar (GecersizTutarException) throws ile bildirilmek
 * ZORUNDA degildir; asagida yalnizca BELGELEME amaciyla yazilmistir.
 */
public class Hesap {

    private final String sahip;
    private double bakiye;

    public Hesap(String sahip, double baslangic) {
        if (baslangic < 0) {
            throw new GecersizTutarException(baslangic);
        }
        this.sahip = sahip;
        this.bakiye = baslangic;
    }

    public String getSahip() {
        return sahip;
    }

    public double getBakiye() {
        return bakiye;
    }

    // Yalnizca denetlenmeyen istisna: sozlesme ihlali.
    public void yatir(double tutar) {
        if (tutar <= 0) {
            throw new GecersizTutarException(tutar);
        }
        bakiye += tutar;
    }

    // Iki farkli sinifta istisna: biri sozlesme ihlali (unchecked),
    // digeri ongorulebilir is durumu (checked -> throws ile bildirilir).
    public void cek(double tutar) throws YetersizBakiyeException {
        if (tutar <= 0) {
            throw new GecersizTutarException(tutar);
        }
        if (tutar > bakiye) {
            throw new YetersizBakiyeException(bakiye, tutar);
        }
        bakiye -= tutar;
    }

    // Istisna FIRLATAN bir metodu cagiran metot iki secenekten birini secer:
    //   (a) yakalar (try-catch),  (b) kendisi de throws ile yukari birakir.
    // Burada (b) secilmistir: transfer, kismi bir aktarim birakmamalidir.
    public void transferEt(Hesap hedef, double tutar) throws YetersizBakiyeException {
        this.cek(tutar);          // basarisiz olursa bakiye hic degismez
        hedef.yatir(tutar);
    }

    @Override
    public String toString() {
        return String.format("Hesap[%s, bakiye=%.2f TL]", sahip, bakiye);
    }
}
