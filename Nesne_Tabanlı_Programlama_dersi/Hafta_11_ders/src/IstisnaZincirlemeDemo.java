/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 9: Istisna zincirleme (exception chaining) ve katman cevirisi.
 *
 * Amac: Katmanli bir uygulamada alt katmanin istisnasini oldugu gibi yukari
 *       birakmak, ust katmani alt katmanin ayrintilarina BAGIMLI kilar.
 *       (Hafta 10'daki "arayuze programla" ilkesinin istisna karsiligi.)
 *
 *       Dogru desen: alt katman istisnasini yakala, kendi katmaninin
 *       istisnasina CEVIR, ama asil nedeni KAYBETME:
 *
 *           catch (NumberFormatException e) {
 *               throw new VeriYuklemeException("...", e);   // <- neden
 *           }
 *
 *       Yigin izinde bu "Caused by:" satiri olarak gorunur ve hata
 *       ayiklamada zincirin tamami izlenebilir.
 *
 *       YANLIS desen (asagida da gosterilir): nedeni gecirmeden yeni istisna
 *       firlatmak. Asil hatanin nerede dogdugu geri donusu olmayan bicimde
 *       kaybolur.
 */
public class IstisnaZincirlemeDemo {

    // Katman icin ozel istisna turu (dosya sonunda tanimli, public degil).
    static class VeriYuklemeException extends Exception {
        VeriYuklemeException(String ileti, Throwable neden) {
            super(ileti, neden);          // <- neden ust sinifa gecirilir
        }
        VeriYuklemeException(String ileti) {
            super(ileti);                 // <- neden KAYBEDILIR
        }
    }

    // --- Alt katman: ham metni sayiya cevirir -------------------------
    static int ayristir(String ham) {
        return Integer.parseInt(ham.trim());     // NumberFormatException
    }

    // --- Orta katman: DOGRU -- nedeni koruyarak cevirir ----------------
    static int notYukleDogru(String ham) throws VeriYuklemeException {
        try {
            return ayristir(ham);
        } catch (NumberFormatException e) {
            throw new VeriYuklemeException("Not alani sayiya cevrilemedi: '" + ham + "'", e);
        }
    }

    // --- Orta katman: YANLIS -- nedeni atar ---------------------------
    static int notYukleYanlis(String ham) throws VeriYuklemeException {
        try {
            return ayristir(ham);
        } catch (NumberFormatException e) {
            throw new VeriYuklemeException("Not alani sayiya cevrilemedi: '" + ham + "'");
        }
    }

    static void zinciriYaz(Throwable t) {
        int seviye = 0;
        while (t != null) {
            String girinti = "  ".repeat(seviye + 1);
            System.out.println(girinti + (seviye == 0 ? "" : "Caused by: ")
                               + t.getClass().getSimpleName() + ": " + t.getMessage());
            t = t.getCause();
            seviye++;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== (1) Basarili ayristirma ===");
        try {
            System.out.println("  '85' -> " + notYukleDogru("85"));
        } catch (VeriYuklemeException e) {
            System.out.println("  " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== (2) DOGRU: neden zincirle birlikte tasiniyor ===");
        try {
            notYukleDogru("seksenbes");
        } catch (VeriYuklemeException e) {
            zinciriYaz(e);
            System.out.println("  Kok neden turu : " + e.getCause().getClass().getName());
            System.out.println("  Kok neden yeri : "
                               + e.getCause().getStackTrace()[0].getMethodName() + "()");
        }

        System.out.println();
        System.out.println("=== (3) YANLIS: neden atildi, iz koptu ===");
        try {
            notYukleYanlis("seksenbes");
        } catch (VeriYuklemeException e) {
            zinciriYaz(e);
            System.out.println("  getCause() -> " + e.getCause());
            System.out.println("  Asil hatanin nerede dogdugu KAYBOLDU.");
        }

        System.out.println();
        System.out.println("=== (4) Uc katmanli zincir ===");
        try {
            try {
                notYukleDogru("x9");
            } catch (VeriYuklemeException e) {
                throw new IllegalStateException("Ogrenci kaydi olusturulamadi", e);
            }
        } catch (IllegalStateException e) {
            zinciriYaz(e);
        }
    }
}
