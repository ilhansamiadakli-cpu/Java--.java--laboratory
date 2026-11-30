/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 3: try - catch - finally akisinin dort senaryosu.
 *
 * Amac: finally blogunun "her durumda calisan blok" oldugunu KANITLAMAK.
 *       Dort senaryo ayni yapiyi dort farkli yoldan terk eder:
 *         (A) Hicbir istisna yok        -> try tamamlanir, finally calisir.
 *         (B) Istisna var, yakalanir    -> catch calisir, finally calisir.
 *         (C) Istisna var, YAKALANMAZ   -> finally calisir, sonra istisna
 *                                          cagirana yayilir.
 *         (D) try icinde return var     -> deger hesaplanir, finally calisir,
 *                                          SONRA donus gerceklesir.
 *
 * Ayrica finally icinde return yazmanin neden bir TUZAK oldugu gosterilir:
 * finally'nin return'u try'in return'unu (ve firlatilan istisnayi) yutar.
 */
public class TryCatchFinallyDemo {

    static void senaryoA() {
        System.out.println("  [A] baslangic");
        try {
            System.out.println("  [A] try  : 10 / 2 = " + (10 / 2));
        } catch (ArithmeticException e) {
            System.out.println("  [A] catch: calismadi");
        } finally {
            System.out.println("  [A] finally: CALISTI");
        }
        System.out.println("  [A] metot normal bitti");
    }

    static void senaryoB() {
        System.out.println("  [B] baslangic");
        try {
            System.out.println("  [B] try  : " + (10 / 0));
            System.out.println("  [B] try  : bu satira gelinmez");
        } catch (ArithmeticException e) {
            System.out.println("  [B] catch: " + e.getMessage());
        } finally {
            System.out.println("  [B] finally: CALISTI");
        }
        System.out.println("  [B] metot normal bitti");
    }

    // Burada catch YOK. Istisna yayilir; finally yine de calisir.
    static void senaryoC() {
        System.out.println("  [C] baslangic");
        try {
            int[] d = new int[3];
            d[5] = 1;                       // ArrayIndexOutOfBoundsException
        } finally {
            System.out.println("  [C] finally: istisna yayilirken bile CALISTI");
        }
        System.out.println("  [C] BU SATIRA GELINMEZ");
    }

    // try icindeki return, finally calistiktan SONRA gerceklesir.
    static int senaryoD() {
        try {
            System.out.println("  [D] try  : donus degeri hesaplaniyor");
            return 42;
        } finally {
            System.out.println("  [D] finally: return'den ONCE calisti");
        }
    }

    // TUZAK: finally icindeki return, try'in dondurdugu degeri EZER.
    @SuppressWarnings("finally")
    static int tuzakYutanFinally() {
        try {
            return 1;                       // bu deger kaybolur
        } finally {
            return 2;                       // kazanan bu
        }
    }

    // TUZAK: finally icindeki return, firlatilan ISTISNAYI da yutar.
    @SuppressWarnings("finally")
    static int tuzakYutulanIstisna() {
        try {
            throw new IllegalStateException("bu istisna hicbir zaman gorulmeyecek");
        } finally {
            return -1;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Senaryo A: istisna yok ===");
        senaryoA();

        System.out.println();
        System.out.println("=== Senaryo B: istisna var, yakalandi ===");
        senaryoB();

        System.out.println();
        System.out.println("=== Senaryo D: try icinde return ===");
        System.out.println("  [D] donen deger: " + senaryoD());

        System.out.println();
        System.out.println("=== TUZAK 1: finally'nin return'u try'i eziyor ===");
        System.out.println("  beklenen 1, gelen: " + tuzakYutanFinally());

        System.out.println();
        System.out.println("=== TUZAK 2: finally'nin return'u istisnayi yutuyor ===");
        System.out.println("  beklenen istisna, gelen: " + tuzakYutulanIstisna());

        System.out.println();
        System.out.println("=== Senaryo C: istisna yakalanmadi ===");
        try {
            senaryoC();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  main: istisna buraya kadar yayildi -> " + e);
        }
        System.out.println();
        System.out.println("Sonuc: finally dort senaryonun DORDUNDE de calisti.");
    }
}
