/*
 * Nesne Yonelimli Programlama - Hafta 13
 * Ornek 1: Sabit boyutlu dizinin uc somut sinirini gostermek
 *
 * Amac: Hafta 12'de CSV dosyasindan okudugumuz kayitlari bir diziye
 * koymaya calisirsak ne olur? Uc ayri sorun cikar:
 *   (1) Boyut onceden bilinmelidir.
 *   (2) Dolu eleman sayisi elle takip edilmelidir.
 *   (3) Silme, elle kaydirma gerektirir.
 * Bu ornek uc sorunu da calisir kodla gosterir; cozum ArrayList'tir.
 */
public class DiziSinirlari {

    /* Dizi dolunca elle buyutme: yeni dizi ac, kopyala, referansi degistir. */
    static Ogrenci[] buyut(Ogrenci[] eski, int adet) {
        Ogrenci[] yeni = new Ogrenci[eski.length * 2];
        for (int i = 0; i < adet; i++) {
            yeni[i] = eski[i];
        }
        System.out.println("  ! dizi buyutuldu: " + eski.length + " -> " + yeni.length);
        return yeni;
    }

    /* Ortadan silme: bosluk birakmamak icin sagdaki her eleman bir sola kayar. */
    static int sil(Ogrenci[] d, int adet, int indis) {
        int kaydirma = 0;
        for (int i = indis; i < adet - 1; i++) {
            d[i] = d[i + 1];
            kaydirma++;
        }
        d[adet - 1] = null;
        System.out.println("  ! silme icin " + kaydirma + " eleman kaydirildi");
        return adet - 1;
    }

    static void yazdir(Ogrenci[] d, int adet) {
        System.out.println("  dizi.length = " + d.length + " , dolu = " + adet);
        for (int i = 0; i < adet; i++) {
            System.out.println("    [" + i + "] " + d[i]);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Boyut onceden bilinmelidir ===");
        Ogrenci[] kayitlar = new Ogrenci[3];   // kac ogrenci gelecek? bilmiyoruz
        int adet = 0;                          // dolu eleman sayaci ELLE tutulur
        System.out.println("  new Ogrenci[3] yazdik ama 5 kayit gelecek.");
        System.out.println("  Dizi olusturuldu: length = " + kayitlar.length
                + " , dolu = " + adet);

        Ogrenci[] gelen = {
            new Ogrenci(101, "Ayse Yilmaz", "Yazilim", 3.42),
            new Ogrenci(102, "Mehmet Demir", "Yazilim", 1.85),
            new Ogrenci(103, "Zeynep Kaya", "Elektrik", 2.90),
            new Ogrenci(104, "Can Ozturk", "Yazilim", 3.05),
            new Ogrenci(105, "Elif Sahin", "Elektrik", 2.10)
        };

        System.out.println("\n=== 2. Dolu eleman sayisi elle takip edilir ===");
        for (Ogrenci o : gelen) {
            if (adet == kayitlar.length) {
                kayitlar = buyut(kayitlar, adet);
            }
            kayitlar[adet] = o;
            adet++;
        }
        yazdir(kayitlar, adet);

        System.out.println("\n=== 3. Silme elle kaydirma gerektirir ===");
        adet = sil(kayitlar, adet, 1);         // 102 numarali kaydi sil
        yazdir(kayitlar, adet);

        System.out.println("\n=== 4. Bos yer israfi ===");
        System.out.println("  ayrilan yer : " + kayitlar.length + " kutu");
        System.out.println("  kullanilan  : " + adet + " kutu");
        System.out.println("  bos duran   : " + (kayitlar.length - adet) + " kutu");

        System.out.println("\nUc islem de is mantigi degil, DEFTER TUTMA isidir.");
        System.out.println("ArrayList bu defteri bizim yerimize tutar.");
    }
}
