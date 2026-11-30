/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 11: Girdi dogrulama dongusu -- istisnanin en yaygin gunluk
 *                 kullanimi.
 *
 * Amac: Kullanici girdisi programcinin denetleyemedigi tek veri kaynagidir.
 *       "Kullanici dogru yazar" varsayimi programi cokerten en sik nedendir.
 *
 *       Dogru desen su uc parcadan olusur:
 *         1. while (true) dongusu       -> gecerli girdi gelene kadar sorar
 *         2. try/catch                  -> bicim hatasini yakalar
 *         3. return                     -> yalnizca gecerli deger donunce cikilir
 *
 *       Not: Bu ornek sinifta calisir olmasi icin Scanner'i klavye yerine
 *       bir METIN uzerinde calistirir (new Scanner(String)). Klavyeden
 *       okumak icin tek degisiklik new Scanner(System.in) yazmaktir;
 *       dogrulama mantigi aynidir.
 */
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class KullaniciGirdisi {

    // (1) HATALI YAKLASIM: dogrudan parseInt. Ilk yanlis girdide coker.
    static int notOkuKorumasiz(Scanner sc) {
        System.out.print("  Not giriniz (0-100): ");
        String satir = sc.next();
        System.out.println(satir);
        return Integer.parseInt(satir);
    }

    // (2) DOGRU YAKLASIM: bicim + aralik dogrulamasi, gecerli girdiye kadar dongu.
    static int notOku(Scanner sc) {
        while (true) {
            System.out.print("  Not giriniz (0-100): ");
            if (!sc.hasNext()) {
                System.out.println("<girdi yok>");
                throw new NoSuchElementException("Girdi akisi bitti");
            }
            String satir = sc.next();
            System.out.println(satir);
            try {
                int not = Integer.parseInt(satir);
                if (not < 0 || not > 100) {
                    // Bicim dogru, ANLAM yanlis: bunu istisna ile degil
                    // dogrudan iletiyle ele almak da mumkundur.
                    System.out.println("    -> Aralik disi. 0 ile 100 arasinda olmali.");
                    continue;
                }
                return not;                      // TEK cikis noktasi
            } catch (NumberFormatException e) {
                System.out.println("    -> Sayi degil: '" + satir + "'. Tekrar deneyin.");
            }
        }
    }

    // (3) Scanner'in kendi istisnasi: nextInt() sayi olmayan girdide
    //     InputMismatchException firlatir VE token'i TUKETMEZ.
    //     sc.next() ile bozuk token atilmazsa sonsuz donguye girilir.
    static int notOkuNextInt(Scanner sc) {
        while (true) {
            System.out.print("  Not giriniz (nextInt): ");
            try {
                int not = sc.nextInt();
                System.out.println(not);
                return not;
            } catch (InputMismatchException e) {
                String bozuk = sc.next();        // KRITIK: bozuk token'i tuket
                System.out.println(bozuk);
                System.out.println("    -> InputMismatchException, token atildi: '" + bozuk + "'");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== (1) Korumasiz okuma: ilk hatali girdide coker ===");
        try (Scanner sc = new Scanner("abc 75")) {
            System.out.println("  Okunan not: " + notOkuKorumasiz(sc));
        } catch (NumberFormatException e) {
            System.out.println("  COKTU -> " + e.getClass().getSimpleName()
                               + ": " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== (2) Dogrulama dongusu: hatalar tolere edilir ===");
        try (Scanner sc = new Scanner("abc -5 250 87")) {
            int not = notOku(sc);
            System.out.println("  Kabul edilen not: " + not);
        }

        System.out.println();
        System.out.println("=== (3) nextInt + InputMismatchException ===");
        try (Scanner sc = new Scanner("xx 93")) {
            int not = notOkuNextInt(sc);
            System.out.println("  Kabul edilen not: " + not);
        }

        System.out.println();
        System.out.println("=== (4) Girdi bitti: son savunma ===");
        try (Scanner sc = new Scanner("abc")) {
            notOku(sc);
        } catch (NoSuchElementException e) {
            System.out.println("  Akis bitti -> " + e.getMessage());
        }

        System.out.println();
        System.out.println("Ozet: bicim hatasi istisna ile, anlam hatasi kosul ile");
        System.out.println("ele alinir; ikisi de dongunun icinde tolere edilir.");
    }
}
