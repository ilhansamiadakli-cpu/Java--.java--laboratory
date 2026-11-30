/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 6b: DENETLENMEYEN (unchecked) ozel istisna sinifi.
 *
 * Amac: YetersizBakiyeException ile karsilastirin. Ikisi de "hata"dir ama
 *       sorumlulari farklidir:
 *
 *   YetersizBakiyeException (extends Exception)
 *       -> Kullanicinin parasi yetmiyor. Kod DOGRUDUR; durum ongorulebilir.
 *          Cagiran taraf telafi edebilir  => DENETLENEN.
 *
 *   GecersizTutarException (extends RuntimeException)
 *       -> Negatif tutar cekilmeye calisiliyor. Bu bir SOZLESME IHLALIDIR;
 *          cagiran kod hatalidir. Telafi edilmez, DUZELTILIR => DENETLENMEYEN.
 *
 *       Kural: "Cagiran makul bir sekilde telafi edebilir mi?" sorusuna
 *       evet ise checked, hayir ise unchecked secilir.
 */
public class GecersizTutarException extends RuntimeException {

    private final double tutar;

    public GecersizTutarException(double tutar) {
        super("Gecersiz tutar: " + tutar + " (tutar pozitif olmalidir)");
        this.tutar = tutar;
    }

    public double getTutar() {
        return tutar;
    }
}
