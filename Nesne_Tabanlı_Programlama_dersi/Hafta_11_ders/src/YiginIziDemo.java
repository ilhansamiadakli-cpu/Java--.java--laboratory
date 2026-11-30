/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 5: Istisnanin cagri yigininda yukari yayilmasi ve yigin izinin
 *                (stack trace) okunmasi.
 *
 * Amac: Bir istisna firlatildigi yerde yakalanmak zorunda degildir. Java
 *       cagri yiginini asagidan yukariya tarar; uyan ilk catch'i bulana
 *       kadar her metodu YARIDA BIRAKIR. Hicbiri yoksa program durur ve
 *       JVM yigin izini yazdirir.
 *
 *       Yigin izinin uc parcasi vardir:
 *         1. satir : istisnanin TAM ADI ve iletisi
 *         at ...   : cagri cercevelerinin listesi -- EN USTTEKI, hatanin
 *                    olustugu satirdir; ALTA dogru inildikce cagiranlara
 *                    gidilir.
 *         Caused by: zincirlenmis (sarmalanmis) asil neden.
 *
 *       Ilk kural: yigin izini okumaya EN USTTEN baslanir ve KENDI
 *       paketinize ait ilk satir aranir.
 */
public class YiginIziDemo {

    // Yigin: main -> katmanA -> katmanB -> katmanC (istisna burada dogar)
    static int katmanC(int bolen) {
        System.out.println("      katmanC girdi");
        int sonuc = 100 / bolen;              // <-- istisna bu satirda dogar
        System.out.println("      katmanC cikti");
        return sonuc;
    }

    static int katmanB(int bolen) {
        System.out.println("    katmanB girdi");
        int sonuc = katmanC(bolen);
        System.out.println("    katmanB cikti");   // istisnada calismaz
        return sonuc;
    }

    static int katmanA(int bolen) {
        System.out.println("  katmanA girdi");
        int sonuc = katmanB(bolen);
        System.out.println("  katmanA cikti");     // istisnada calismaz
        return sonuc;
    }

    public static void main(String[] args) {
        System.out.println("=== (1) Normal akis: hicbir metot yarida kalmaz ===");
        System.out.println("sonuc = " + katmanA(4));

        System.out.println();
        System.out.println("=== (2) Istisna akisi: uc metot da yarida kaldi ===");
        try {
            System.out.println("sonuc = " + katmanA(0));
        } catch (ArithmeticException e) {
            System.out.println("main: istisna uc katman yukari yayilarak geldi.");
            System.out.println("  Tur   : " + e.getClass().getName());
            System.out.println("  Ileti : " + e.getMessage());

            System.out.println("  Yigin izi cerceveleri:");
            StackTraceElement[] cerceveler = e.getStackTrace();
            for (int i = 0; i < cerceveler.length; i++) {
                StackTraceElement c = cerceveler[i];
                System.out.println("    [" + i + "] " + c.getClassName() + "."
                                   + c.getMethodName() + "  (satir "
                                   + c.getLineNumber() + ")");
            }
            System.out.println("  [0] hatanin DOGDUGU yer, son indis main'dir.");
        }

        System.out.println();
        System.out.println("=== (3) Yakalanmayan istisnada JVM ne yazar ===");
        System.out.println("Asagidaki cagri korumasizdir; program burada bitecek");
        System.out.println("ve JVM yigin izini standart hata akisina yazacaktir.");
        katmanA(0);
        System.out.println("BU SATIR HIC YAZDIRILMAZ.");
    }
}
