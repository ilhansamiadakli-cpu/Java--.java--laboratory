/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 10: finally ile kaynak kapatma vs. try-with-resources.
 *
 * Amac: Hafta 05'te AutoCloseable'i ve try-with-resources'i tanitmistik.
 *       O hafta soru "nesne nasil olur?" idi; bu hafta soru "hata olursa
 *       kaynak yine de kapanir mi?" olacak.
 *
 *       Uc senaryo karsilastirilir:
 *         (A) Hicbir kapatma yok            -> kaynak sizar.
 *         (B) finally ile elle kapatma      -> calisir ama gurultulu ve
 *                                              BASTIRILAN ISTISNA sorunu var.
 *         (C) try-with-resources            -> kisa, dogru sirali (ters),
 *                                              bastirilan istisnayi KORUR.
 *
 *       Kural: AutoCloseable gercekleyen her sey try-with-resources ile
 *       kullanilir. finally ile kapatma artik eski bir desendir.
 */
public class KaynakYonetimi {

    // Dosya, veritabani baglantisi ya da soket yerine gecen basit bir kaynak.
    static class Kaynak implements AutoCloseable {
        private final String ad;
        private final boolean kapanirkenPatla;

        Kaynak(String ad) {
            this(ad, false);
        }

        Kaynak(String ad, boolean kapanirkenPatla) {
            this.ad = ad;
            this.kapanirkenPatla = kapanirkenPatla;
            System.out.println("    ACILDI  : " + ad);
        }

        void kullan(boolean patla) {
            System.out.println("    KULLAN  : " + ad);
            if (patla) {
                throw new IllegalStateException("Kaynak okunamadi: " + ad);
            }
        }

        @Override
        public void close() {
            System.out.println("    KAPANDI : " + ad);
            if (kapanirkenPatla) {
                throw new IllegalStateException("Kapatma hatasi: " + ad);
            }
        }
    }

    // (A) Kapatma yok: istisna olunca kaynak acik kalir.
    static void kapatmasiz() {
        Kaynak k = new Kaynak("A-veritabani");
        k.kullan(true);        // istisna: asagidaki satira gelinmez
        k.close();             // ASLA calismaz -> sizinti
    }

    // (B) finally ile elle kapatma: dogru ama uzun.
    static void finallyIle() {
        Kaynak k = null;
        try {
            k = new Kaynak("B-veritabani");
            k.kullan(true);
        } finally {
            if (k != null) {   // null kontrolu unutulursa NullPointerException
                k.close();
            }
        }
    }

    // (C) try-with-resources: kaynak parantez icinde acilir, otomatik kapanir.
    static void twrIle() {
        try (Kaynak k = new Kaynak("C-veritabani")) {
            k.kullan(true);
        }
    }

    // (D) Iki kaynak: kapanma sirasi ACILISIN TERSIDIR.
    static void ikiKaynak() {
        try (Kaynak birinci = new Kaynak("D1-dosya");
             Kaynak ikinci  = new Kaynak("D2-baglanti")) {
            birinci.kullan(false);
            ikinci.kullan(false);
        }
    }

    // (E) Hem govde hem close istisna firlatirsa: govdedeki KAZANIR,
    //     close'daki BASTIRILIR ama kaybolmaz (getSuppressed ile okunur).
    static void bastirilanIstisna() {
        try (Kaynak k = new Kaynak("E-dosya", true)) {
            k.kullan(true);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== (A) Kapatma yok: kaynak sizar ===");
        try {
            kapatmasiz();
        } catch (IllegalStateException e) {
            System.out.println("    HATA    : " + e.getMessage());
            System.out.println("    -> 'KAPANDI' satiri hic yazilmadi. Sizinti.");
        }

        System.out.println();
        System.out.println("=== (B) finally ile: calisir, ama 5 satir gurultu ===");
        try {
            finallyIle();
        } catch (IllegalStateException e) {
            System.out.println("    HATA    : " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== (C) try-with-resources: 3 satir, ayni garanti ===");
        try {
            twrIle();
        } catch (IllegalStateException e) {
            System.out.println("    HATA    : " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== (D) Iki kaynak: kapanma sirasi acilisin tersi ===");
        ikiKaynak();

        System.out.println();
        System.out.println("=== (E) Bastirilan istisna kaybolmaz ===");
        try {
            bastirilanIstisna();
        } catch (IllegalStateException e) {
            System.out.println("    ASIL istisna      : " + e.getMessage());
            for (Throwable b : e.getSuppressed()) {
                System.out.println("    BASTIRILAN istisna: " + b.getMessage());
            }
            System.out.println("    finally deseninde bastirilan istisna KAYBOLURDU.");
        }
    }
}
