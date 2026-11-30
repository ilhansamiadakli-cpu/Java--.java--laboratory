/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 1: MOTIVASYON - C'den tasidigimiz "donus kodu" deseninin cokusu.
 *
 * Amac: Hafta 10'da katmanli bir tasarim kurduk (arayuz -> gerceklestirme).
 *       Ama hata bildirimini hala C aliskanligiyla yapiyoruz: metot basarisiz
 *       olunca -1 gibi ozel bir deger donduruyor, cagiran taraf bunu KONTROL
 *       ETMEK ZORUNDA kaliyor.
 *
 *       Bu dosya desenin uc kirilma noktasini calisir halde gosterir:
 *         (1) Donus kodu SESSIZCE gormezden gelinebilir.
 *         (2) Hata kodu ile gecerli sonuc ayni kumede olabilir (-1 hem hata
 *             hem gecerli bir bakiye degisimi olabilir).
 *         (3) Kontrol kodu is mantigini bogar: her cagriyi bir if sarar.
 *
 *       Bu uc sorunun tamami Java istisnalariyla cozulur (Ders Ornegi 2).
 */
public class DonusKoduDemo {

    // C'deki gibi: basarili ise sonuc, hatali ise -1 doner.
    // Sorun: -1 gecerli bir bolme sonucu da olabilir (ornegin -10 / 10).
    static int bolDonusKodu(int a, int b) {
        if (b == 0) {
            return -1;          // "hata" -- ama bu bir HATA MI, SONUC MU?
        }
        return a / b;
    }

    // C'deki errno benzeri kuresel hata bayragi. Ayni sorun: kimse okumak
    // zorunda degildir ve bir sonraki cagri onu ezer.
    static int sonHata = 0;

    static int bolErrno(int a, int b) {
        sonHata = 0;
        if (b == 0) {
            sonHata = 1;        // 1 = sifira bolme
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        System.out.println("=== (1) Donus kodu sessizce gormezden gelinebilir ===");
        // Programci if yazmayi UNUTTU. Derleyici hicbir sey soylemiyor.
        int sonuc = bolDonusKodu(100, 0);
        System.out.println("Hesaplanan deger : " + sonuc);
        System.out.println("Bu deger raporda -1 olarak yazilacak. Hata kayboldu.");

        System.out.println();
        System.out.println("=== (2) Hata kodu ile gecerli sonuc ayirt edilemiyor ===");
        int a = bolDonusKodu(-10, 10);   // gecerli hesap, sonuc -1
        int b = bolDonusKodu(100, 0);    // hata, sonuc -1
        System.out.println("-10 / 10  -> " + a + "  (GECERLI sonuc)");
        System.out.println("100 / 0   -> " + b + "  (HATA gostergesi)");
        System.out.println("Iki cagri ayni degeri dondurdu: " + (a == b));

        System.out.println();
        System.out.println("=== (3) errno deseni: bayrak bir sonraki cagrida silinir ===");
        int x = bolErrno(100, 0);        // hata olustu, sonHata = 1
        int y = bolErrno(20, 4);         // bu cagri bayragi SIFIRLADI
        System.out.println("Ilk cagri sonucu  : " + x);
        System.out.println("Ikinci cagri sonucu: " + y);
        System.out.println("sonHata bayragi   : " + sonHata + "  (ilk hata kayboldu)");

        System.out.println();
        System.out.println("=== (4) Kontrol kodu is mantigini boguyor ===");
        int toplam = 0;
        int[][] islemler = { {100, 5}, {80, 0}, {90, 3} };
        for (int[] islem : islemler) {
            int r = bolDonusKodu(islem[0], islem[1]);
            if (r == -1) {                                   // kontrol satiri
                System.out.println("  ATLANDI : " + islem[0] + " / " + islem[1]);
                continue;                                    // kontrol satiri
            }                                                // kontrol satiri
            toplam += r;
            System.out.println("  ISLENDI : " + islem[0] + " / " + islem[1] + " = " + r);
        }
        System.out.println("Toplam: " + toplam);
        System.out.println("Dort satirlik is mantigi, uc satirlik kontrol kodu tasiyor.");
    }
}
