/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 8: Ozel istisnalarin kullanimi -- checked ve unchecked farki
 *                calisir halde.
 *
 * Amac:
 *   (1) Denetlenen istisna cagiran tarafi derleyici duzeyinde ZORLAR.
 *   (2) Istisna nesnesine alan eklemek, metin ayristirmayi gereksiz kilar.
 *   (3) Denetlenmeyen istisna sozlesme ihlalini isaret eder; onu yakalamak
 *       degil, kodu duzeltmek gerekir.
 *   (4) transferEt() atomiktir: cek() basarisiz olursa yatir() hic calismaz.
 */
public class OzelIstisnaDemo {

    public static void main(String[] args) {
        Hesap ayse = new Hesap("Ayse Yilmaz", 1500.00);
        Hesap mert = new Hesap("Mert Kaya", 300.00);

        System.out.println("=== Baslangic durumu ===");
        System.out.println("  " + ayse);
        System.out.println("  " + mert);

        System.out.println();
        System.out.println("=== (1) Denetlenen istisna: yakalamak ZORUNLU ===");
        try {
            ayse.cek(400.00);
            System.out.println("  400.00 TL cekildi -> " + ayse);
        } catch (YetersizBakiyeException e) {
            System.out.println("  Beklenmedik: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== (2) Istisnanin alanlari metin ayristirmayi gereksiz kilar ===");
        try {
            ayse.cek(5000.00);
            System.out.println("  BU SATIRA GELINMEZ");
        } catch (YetersizBakiyeException e) {
            System.out.println("  Ileti  : " + e.getMessage());
            System.out.printf("  Eksik  : %.2f TL%n", e.getEksik());
            System.out.printf("  Oneri  : Once %.2f TL yatirmalisiniz.%n", e.getEksik());
        }

        System.out.println();
        System.out.println("=== (3) Denetlenmeyen istisna: derleyici zorlamaz ===");
        System.out.println("  ayse.yatir(-50) cagrisi try olmadan da DERLENIR.");
        try {
            ayse.yatir(-50.00);
        } catch (GecersizTutarException e) {
            System.out.println("  Yakalandi (ama asil cozum kodu duzeltmektir):");
            System.out.println("    " + e.getMessage());
            System.out.println("    Sorunlu tutar: " + e.getTutar());
        }

        System.out.println();
        System.out.println("=== (4) transferEt atomiktir ===");
        System.out.println("  Once basarili transfer: 200.00 TL");
        try {
            ayse.transferEt(mert, 200.00);
        } catch (YetersizBakiyeException e) {
            System.out.println("  " + e.getMessage());
        }
        System.out.println("    " + ayse);
        System.out.println("    " + mert);

        System.out.println("  Simdi basarisiz transfer: 9000.00 TL");
        try {
            ayse.transferEt(mert, 9000.00);
        } catch (YetersizBakiyeException e) {
            System.out.println("    Reddedildi: " + e.getMessage());
        }
        System.out.println("    " + ayse + "   (degismedi)");
        System.out.println("    " + mert + "   (degismedi)");

        System.out.println();
        System.out.println("=== (5) Toplu islem: her hata tek tek raporlanir ===");
        double[] talepler = {100.00, 50000.00, 250.00, -30.00};
        for (double t : talepler) {
            try {
                ayse.cek(t);
                System.out.printf("  %10.2f TL -> BASARILI, kalan %.2f TL%n", t, ayse.getBakiye());
            } catch (YetersizBakiyeException e) {
                System.out.printf("  %10.2f TL -> RET (bakiye yetersiz, eksik %.2f TL)%n",
                                  t, e.getEksik());
            } catch (GecersizTutarException e) {
                System.out.printf("  %10.2f TL -> RET (gecersiz tutar)%n", t);
            }
        }
        System.out.println("  Son durum: " + ayse);
    }
}
