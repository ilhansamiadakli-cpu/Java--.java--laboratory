/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 12: Istisna ANTI-DESENLERI ve dogru karsiliklari.
 *
 * Amac: Istisna mekanizmasi yanlis kullanildiginda, hatayi gizleyerek
 *       donus kodu deseninden DAHA tehlikeli hale gelir. Bes anti-desen:
 *
 *   A1  Bos catch             : hata yutulur, program yanlis veriyle devam eder.
 *   A2  catch (Exception e)   : ilgisiz hatalar da yakalanir, gercek hata gizlenir.
 *   A3  e.printStackTrace()   : "ele aldim" sanilir; aslinda hicbir sey yapilmaz.
 *   A4  Akis denetimi olarak  : istisna dongu sonlandirmak icin kullanilir;
 *       istisna kullanmak       yavas, okunmaz ve gercek hatayi maskeler.
 *   A5  Cok genis try         : hangi satirin hata verdigi belirsizlesir.
 *
 * Her anti-desenin yaninda DOGRU karsiligi calisir halde verilmistir.
 */
public class AntiDesenDemo {

    static int[] notlar = {70, 85, 90};

    // --- A1: BOS CATCH ------------------------------------------------
    static int ortalamaYanlisA1(String[] ham) {
        int toplam = 0, adet = 0;
        for (String s : ham) {
            try {
                toplam += Integer.parseInt(s);
                adet++;
            } catch (NumberFormatException e) {
                // hicbir sey yapilmiyor -- hata YUTULDU
            }
        }
        return adet == 0 ? 0 : toplam / adet;
    }

    static int ortalamaDogruA1(String[] ham) {
        int toplam = 0, adet = 0, atlanan = 0;
        for (String s : ham) {
            try {
                toplam += Integer.parseInt(s);
                adet++;
            } catch (NumberFormatException e) {
                atlanan++;
                System.out.println("    UYARI: gecersiz kayit atlandi -> '" + s + "'");
            }
        }
        System.out.println("    " + adet + " kayit islendi, " + atlanan + " kayit atlandi.");
        return adet == 0 ? 0 : toplam / adet;
    }

    // --- A4: AKIS DENETIMI OLARAK ISTISNA ------------------------------
    static int toplaYanlisA4() {
        int toplam = 0;
        int i = 0;
        try {
            while (true) {
                toplam += notlar[i];      // dizi bitince istisna ile cikilir
                i++;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            return toplam;                // "donguyu istisna bitirdi"
        }
    }

    static int toplaDogruA4() {
        int toplam = 0;
        for (int not : notlar) {          // sinir kosulu ACIKCA yazilir
            toplam += not;
        }
        return toplam;
    }

    // --- A5: COK GENIS try ---------------------------------------------
    static void genisTry(String ham, int bolen) {
        try {
            int deger = Integer.parseInt(ham);
            int oran = deger / bolen;
            int[] d = new int[oran];
            d[oran] = 1;
            System.out.println("    tamam");
        } catch (Exception e) {
            // Uc farkli hata ayni yerde bitiyor; hangisi oldugu belirsiz.
            System.out.println("    Bir hata olustu (hangisi belirsiz)");
        }
    }

    static void darTry(String ham, int bolen) {
        int deger;
        try {
            deger = Integer.parseInt(ham);
        } catch (NumberFormatException e) {
            System.out.println("    Girdi sayiya cevrilemedi: '" + ham + "'");
            return;
        }
        if (bolen == 0) {
            System.out.println("    Bolen sifir olamaz.");
            return;
        }
        System.out.println("    oran = " + (deger / bolen));
    }

    public static void main(String[] args) {
        String[] ham = {"70", "seksen", "90"};

        System.out.println("=== A1: bos catch, hatayi yutar ===");
        System.out.println("  Dosyada 3 ogrenci var; rapor '3 ogrencinin ortalamasi' diyecek.");
        System.out.println("  YANLIS ortalama: " + ortalamaYanlisA1(ham));
        System.out.println("  -> Sayi dogru gorunuyor, ama yalnizca 2 kayittan hesaplandi");
        System.out.println("     ve bunu HIC KIMSE bilmiyor. Hata sessizce yutuldu.");
        System.out.println("  DOGRU surum ayni sayiyi uretir, ama gorunur kilar:");
        System.out.println("  DOGRU ortalama : " + ortalamaDogruA1(ham));

        System.out.println();
        System.out.println("=== A2: catch (Exception e) gercek hatayi gizler ===");
        try {
            String s = null;
            System.out.println("  " + Integer.parseInt(s));
        } catch (Exception e) {
            System.out.println("  'Sayi bicimi hatali' diye rapor edilirdi, oysa gercek hata: "
                               + e.getClass().getSimpleName());
        }

        System.out.println();
        System.out.println("=== A3: printStackTrace ele almak degildir ===");
        System.out.println("  Konsola yazmak: kullanici gormez, sunucu gunlugu tasar,");
        System.out.println("  program yanlis veriyle devam eder. Ya telafi et, ya yukari birak.");

        System.out.println();
        System.out.println("=== A4: istisna ile dongu bitirmek ===");
        System.out.println("  YANLIS toplam: " + toplaYanlisA4());
        System.out.println("  DOGRU  toplam: " + toplaDogruA4());
        System.out.println("  Ikisi de 245; ama ilki dizi bosken ArrayIndex yerine 0 doner");
        System.out.println("  ve gercek bir dizi hatasini normal cikis sanardi.");

        System.out.println();
        System.out.println("=== A5: cok genis try vs. dar try ===");
        System.out.println("  Genis try, girdi 'abc':");
        genisTry("abc", 2);
        System.out.println("  Genis try, bolen 0:");
        genisTry("10", 0);
        System.out.println("  Dar try, girdi 'abc':");
        darTry("abc", 2);
        System.out.println("  Dar try, bolen 0:");
        darTry("10", 0);
        System.out.println("  Dar try her iki durumda da NE oldugunu soyluyor.");
    }
}
