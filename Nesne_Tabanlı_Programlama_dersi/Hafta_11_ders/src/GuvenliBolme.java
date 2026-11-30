/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 2: try-catch ile ayni problemin cozumu.
 *
 * Amac: Ders Ornegi 1'de donus kodu deseninin uc kirilma noktasini gorduk.
 *       Java'nin cevabi sudur: metot BASARISIZ olduysa bir DEGER dondurmez;
 *       normal akisi terk eder ve bir ISTISNA NESNESI firlatir.
 *
 *       Boylece:
 *         (1) Istisna gormezden gelinemez -- yakalanmazsa program durur.
 *         (2) Hata, gecerli sonuc kumesiyle karismaz (donus turu int kalir).
 *         (3) Is mantigi try blogunda, hata mantigi catch blogunda toplanir;
 *             ikisi birbirine karismaz.
 *
 * Not: 10 / 0 ifadesi Java'da zaten ArithmeticException firlatir. Asagida
 *      hem dilin kendi firlattigi istisnayi hem de bizim throw ile
 *      firlattigimiz istisnayi gosteriyoruz.
 */
public class GuvenliBolme {

    // Java'nin kendi davranisi: kontrol yazmasak bile int bolmede
    // sifira bolme ArithmeticException firlatir.
    static int bolHam(int a, int b) {
        return a / b;
    }

    // Kendi kontrolumuz: daha anlamli bir ileti ile biz firlatiyoruz.
    static int bol(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Bolen sifir olamaz: " + a + " / " + b);
        }
        return a / b;
    }

    public static void main(String[] args) {
        System.out.println("=== (1) Istisna gormezden gelinemez ===");
        try {
            int sonuc = bolHam(100, 0);
            System.out.println("Bu satir ASLA calismaz. sonuc = " + sonuc);
        } catch (ArithmeticException e) {
            System.out.println("Yakalandi -> " + e);
            System.out.println("Istisna turu    : " + e.getClass().getName());
            System.out.println("Istisna iletisi : " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== (2) Gecerli sonuc ile hata artik karismiyor ===");
        try {
            System.out.println("-10 / 10 = " + bol(-10, 10));   // -1 GECERLI sonuctur
            System.out.println("100 / 0  = " + bol(100, 0));    // buraya gelinmez
        } catch (ArithmeticException e) {
            System.out.println("Hata     : " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== (3) Is mantigi ile hata mantigi ayrildi ===");
        int toplam = 0;
        int[][] islemler = { {100, 5}, {80, 0}, {90, 3} };
        for (int[] islem : islemler) {
            try {
                int r = bol(islem[0], islem[1]);     // saf is mantigi
                toplam += r;                          // saf is mantigi
                System.out.println("  ISLENDI : " + islem[0] + " / " + islem[1] + " = " + r);
            } catch (ArithmeticException e) {
                System.out.println("  ATLANDI : " + e.getMessage());
            }
        }
        System.out.println("Toplam: " + toplam);

        System.out.println();
        System.out.println("=== (4) Yakalanmayan istisna programi durdurur ===");
        System.out.println("Asagidaki cagri try disindadir; program burada bitecek.");
        System.out.println("Sonuc: " + bol(7, 0));
        System.out.println("BU SATIR HIC YAZDIRILMAZ.");
    }
}
