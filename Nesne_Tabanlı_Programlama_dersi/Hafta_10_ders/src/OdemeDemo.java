/*
 * Nesne Yonelimli Programlama - Hafta 10
 * Ders Ornegi 7: "Arayuze programla" ilkesinin somut gosterimi.
 *
 * Amac: Kasa sinifi hicbir gerceklestirmenin adini bilmez; yalnizca Odeme
 *       arayuzunu tanir. Yeni bir odeme turu eklendiginde Kasa'nin TEK bir
 *       satiri bile degismez (acik-kapali ilkesi, Hafta 09).
 */
public class OdemeDemo {

    public static void main(String[] args) {
        Odeme[] sepet = {
            new KrediKarti(2400.00, 6),
            new Havale(7500.00),
            new Havale(950.00),
            new KapidaOdeme(310.00, "Trabzon-Of"),
            new KrediKarti(18000.00, 12)      // komisyon tavana takilir
        };

        System.out.println("=== 1) Kasa: tur adi hic gecmiyor ===");
        for (Odeme o : sepet) {
            System.out.println("  " + o);
        }
        System.out.println(String.format("  %-14s %38.2f", "TOPLAM",
                                         Odeme.toplam(sepet)));

        System.out.println();
        System.out.println("=== 2) default metodu ezenler / ezmeyenler ===");
        for (Odeme o : sepet) {
            System.out.println("  " + o.onayMesaji());
        }

        System.out.println();
        System.out.println("=== 3) Arayuzun sabiti: komisyon tavani ===");
        System.out.println("  Odeme.KOMISYON_TAVANI = " + Odeme.KOMISYON_TAVANI);
        Odeme buyuk = new KrediKarti(18000.00, 12);
        System.out.println("  Tavansiz olsaydi komisyon = "
                           + String.format("%.2f", 18000.00 * 0.015 * 12));
        System.out.println("  Tavanli komisyon          = "
                           + String.format("%.2f", buyuk.komisyon()));

        System.out.println();
        System.out.println("=== 4) Coklu miras problemi arayuzle cozuluyor ===");
        KapidaOdeme k = new KapidaOdeme(310.00, "Trabzon-Of");
        KuryeIslemi ki = k;      // sinif hiyerarsisinden gelen yuz
        Odeme       od = k;      // arayuzden gelen yuz
        System.out.println("  KuryeIslemi yuzu : " + ki.teslimatNotu());
        System.out.println("  Odeme yuzu       : " + od.satir("Kapida odeme"));
        System.out.println("  Bir sinif: 1 extends + N implements.");

        System.out.println();
        System.out.println("=== 5) Yeni tur eklemenin maliyeti ===");
        Odeme kripto = new Odeme() {              // isimsiz (anonim) sinif
            @Override
            public double tutar() {
                return 1000.00;
            }

            @Override
            public double komisyon() {
                return 4.75;
            }

            @Override
            public String onayMesaji() {
                return "Zincir onayi bekleniyor.";
            }
        };
        System.out.println("  " + kripto.satir("Kripto"));
        System.out.println("  " + kripto.onayMesaji());
        System.out.println("  Kasa kodu DEGISMEDI; yalnizca yeni bir");
        System.out.println("  gerceklestirme eklendi.");

        System.out.println();
        System.out.println("=== 6) Metot imzalarinda arayuz kullanmak ===");
        System.out.println("  enPahali(sepet) = "
                           + enPahali(sepet).satir("Secilen"));
    }

    // Parametre turu de donus turu de ARAYUZDUR.
    static Odeme enPahali(Odeme[] dizi) {
        Odeme enIyi = dizi[0];
        for (Odeme o : dizi) {
            if (o.odenecek() > enIyi.odenecek()) {
                enIyi = o;
            }
        }
        return enIyi;
    }
}
