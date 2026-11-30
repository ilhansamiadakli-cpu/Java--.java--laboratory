/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 4: Coklu catch, catch sirasi ve cok yakalayanli (multi-catch)
 *                sozdizimi.
 *
 * Amac: Bir try blogu birden cok turde istisna uretebilir. Java bunlari
 *       yukaridan asagiya SIRAYLA dener ve UYAN ILK catch'i calistirir.
 *
 *       Bu yuzden iki kural vardir:
 *         Kural 1: Ozel (alt) turler once, genel (ust) turler sonra yazilir.
 *         Kural 2: Ust turu once yazmak DERLEME HATASIDIR
 *                  ("unreachable catch block").
 *
 *       Govdeleri ayni olan catch bloklari, catch (A | B e) sozdizimiyle
 *       tek blokta birlestirilir. Bu sozdiziminde e degiskeni ortulu final'dir
 *       ve turu iki turun en yakin ortak atasidir.
 *
 * Not: Hafta 09'da ogrendigimiz cok bicimlilik burada dogrudan is basindadir.
 *      catch (Exception e) bir ArithmeticException'i de yakalar, cunku
 *      ArithmeticException IS-A Exception'dir.
 */
public class CokluCatchDemo {

    // Ayni metot, girdiye gore uc farkli istisna uretir.
    static void isle(int secim) {
        int[] dizi = {10, 20, 30};
        String metin = null;

        if (secim == 1) {
            System.out.println("    sonuc: " + (dizi[0] / 0));       // Arithmetic
        } else if (secim == 2) {
            System.out.println("    sonuc: " + dizi[9]);             // ArrayIndex
        } else if (secim == 3) {
            System.out.println("    sonuc: " + metin.length());      // NullPointer
        } else if (secim == 4) {
            System.out.println("    sonuc: " + Integer.parseInt("abc")); // NumberFormat
        } else {
            System.out.println("    sonuc: " + (dizi[2] / 3));       // istisna yok
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Kural 1: ozel turler once, genel tur en sonda ===");
        for (int secim = 1; secim <= 5; secim++) {
            System.out.println("  secim = " + secim);
            try {
                isle(secim);
            } catch (ArithmeticException e) {
                System.out.println("    [1] ArithmeticException      : " + e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("    [2] ArrayIndexOutOfBounds    : " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("    [3] NullPointerException     : yakalandi");
            } catch (RuntimeException e) {
                System.out.println("    [4] RuntimeException (genel) : "
                                   + e.getClass().getSimpleName());
            }
        }

        System.out.println();
        System.out.println("=== Multi-catch: iki turu tek blokta yakalamak ===");
        for (int secim : new int[] {2, 4}) {
            try {
                isle(secim);
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
                // e'nin STATIK turu iki turun ortak atasidir (IllegalArgumentException
                // degil, RuntimeException). Bu yuzden yalnizca ortak uyeler cagrilabilir.
                System.out.println("  Girdi hatasi (" + e.getClass().getSimpleName()
                                   + ") : " + e.getMessage());
            }
        }

        System.out.println();
        System.out.println("=== Cok bicimlilik: tek catch hepsini yakalar ===");
        for (int secim = 1; secim <= 4; secim++) {
            try {
                isle(secim);
            } catch (Exception e) {
                System.out.println("  " + e.getClass().getSimpleName()
                                   + " -> Exception ile yakalandi (IS-A iliskisi)");
            }
        }
        System.out.println();
        System.out.println("Ancak catch (Exception e) yazmak bir ANTI-DESENDIR:");
        System.out.println("hangi hatanin olustugunu ve nasil telafi edilecegini gizler.");
    }
}
