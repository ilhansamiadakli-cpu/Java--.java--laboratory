/*
 * Nesne Yonelimli Programlama - Hafta 10
 * Ders Ornegi 11: Derleyicinin YAKALAMADIGI iki tuzak.
 *
 * Amac: Bu haftanin hatalarinin cogunu derleyici yakalar (soyut sinifi
 *       ornekleme, soyut metodu yazmama, kardes default cakismasi).
 *       Asagidaki iki hatayi ise YAKALAMAZ; program derlenir, calisir ve
 *       sessizce yanlis sonuc uretir.
 *
 *         TUZAK 1: Soyut sinifin YAPICISINDAN soyut metot cagirmak.
 *                  Alt sinifin alanlari henuz baslatilmamistir (Hafta 05'teki
 *                  nesne baslatma sirasi). Sonuc: 0 / null.
 *         TUZAK 2: Arayuz sabitinin "sabit" olmasi. Referans final'dir ama
 *                  gosterdigi nesnenin ICI degisebilir.
 */

abstract class Rapor {

    protected final String basligiOlusanRapor;

    protected Rapor() {
        // TEHLIKE: basligi() soyut bir metottur ve ALT SINIFTA gerceklesir.
        // Alt sinif yapicisinin govdesi HENUZ CALISMADI.
        this.basligiOlusanRapor = basligi();
    }

    protected abstract String basligi();
}

class AylikRapor extends Rapor {

    private final String ay;         // super() bittikten SONRA atanir

    AylikRapor(String ay) {
        super();                     // burada basligi() cagriliyor
        this.ay = ay;                // ...ama ay hala null idi
    }

    @Override
    protected String basligi() {
        return "Aylik rapor: " + ay;
    }

    public String gec() {
        return basligi();            // simdi ay dolu
    }

    public String erken() {
        return basligiOlusanRapor;   // yapici sirasinda uretilmisti
    }
}

// DOGRU TASARIM: yapicida soyut metot cagirilmaz; deger parametre olarak alinir
// ya da hesaplama tembel (lazy) yapilir.
abstract class RaporDuzgun {

    protected final String kaynak;

    protected RaporDuzgun(String kaynak) {
        this.kaynak = kaynak;
    }

    public String baslik() {         // her cagrida taze hesaplanir
        return basligi();
    }

    protected abstract String basligi();
}

class AylikRaporDuzgun extends RaporDuzgun {

    private final String ay;

    AylikRaporDuzgun(String ay) {
        super("bordro");
        this.ay = ay;
    }

    @Override
    protected String basligi() {
        return "Aylik rapor: " + ay + " (" + kaynak + ")";
    }
}

interface Ayarlar {
    // Referans final'dir; dizi NESNESI degildir.
    int[] VARSAYILAN_ESIKLER = { 50, 60, 70 };
    String SURUM = "1.0";
}

public class SoyutTuzaklarDemo {

    public static void main(String[] args) {
        System.out.println("=== TUZAK 1: yapicidan soyut metot cagirmak ===");
        AylikRapor r = new AylikRapor("Ekim");
        System.out.println("  erken() [yapici sirasinda] : " + r.erken());
        System.out.println("  gec()   [yapici sonrasi]   : " + r.gec());
        System.out.println("  Ayni metot, iki farkli sonuc. Derleyici sessiz.");

        System.out.println();
        System.out.println("  Duzgun tasarim:");
        RaporDuzgun rd = new AylikRaporDuzgun("Ekim");
        System.out.println("  rd.baslik() = " + rd.baslik());

        System.out.println();
        System.out.println("=== TUZAK 2: arayuz sabiti gercekten sabit mi? ===");
        System.out.println("  Baslangic : " + java.util.Arrays.toString(
                Ayarlar.VARSAYILAN_ESIKLER));
        Ayarlar.VARSAYILAN_ESIKLER[0] = 999;     // DERLENIR!
        System.out.println("  Degisim sonrasi : " + java.util.Arrays.toString(
                Ayarlar.VARSAYILAN_ESIKLER));
        System.out.println("  final REFERANSI korur, NESNEYI korumaz.");
        System.out.println("  Cozum: arayuze degistirilebilir nesne koymamak,");
        System.out.println("  degistirilemez (immutable) tur kullanmak.");

        System.out.println();
        System.out.println("=== 3) Degismeyen sabit ===");
        System.out.println("  Ayarlar.SURUM = " + Ayarlar.SURUM);
        System.out.println("  String degistirilemezdir; bu sabit guvenlidir.");

        System.out.println();
        System.out.println("=== 4) Sabit arayuzu ANTI-DESENI ===");
        System.out.println("  Yalnizca sabit tasiyan arayuz yazip siniflara");
        System.out.println("  implements etmek KOTU bir aliskanliktir:");
        System.out.println("  sabitler sinifin genel API'sine sizar.");
        System.out.println("  Dogrusu: final bir yardimci sinifta static final alan.");
    }
}
