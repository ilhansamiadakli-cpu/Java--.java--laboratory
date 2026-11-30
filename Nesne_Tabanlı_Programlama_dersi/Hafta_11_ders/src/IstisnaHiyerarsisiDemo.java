/*
 * Nesne Yonelimli Programlama - Hafta 11
 * Ders Ornegi 13: Throwable hiyerarsisi -- Error, Exception, RuntimeException.
 *
 * Amac: Hafta 07'de miras, Hafta 09'da cok bicimlilik ogrendik. Istisna
 *       sistemi bu iki kavramin uzerine kurulmustur: catch bir TUR eslemesidir
 *       ve alt turler ust tur ile yakalanir.
 *
 *                    Throwable
 *                    /       \
 *                Error       Exception
 *              (yakalanmaz)   /      \
 *                       (checked)  RuntimeException
 *                                   (unchecked)
 *
 *       Uc kural:
 *         1. Error   : JVM duzeyinde onarilamaz durum (OutOfMemoryError,
 *                      StackOverflowError). YAKALANMAZ, engellenir.
 *         2. Exception (RuntimeException disi) : DENETLENEN. Derleyici
 *                      yakalamayi ya da throws bildirimini ZORUNLU kilar.
 *         3. RuntimeException : DENETLENMEYEN. Programlama hatasidir;
 *                      duzeltilir, yakalanmaz.
 *
 *       Bu program uc dalin da orneklerini calisir halde uretir ve
 *       instanceof ile hiyerarsideki yerlerini dogrular.
 */
public class IstisnaHiyerarsisiDemo {

    static void turuYaz(Throwable t) {
        // Sinif zincirini Throwable'a kadar yukari yurur.
        StringBuilder zincir = new StringBuilder();
        for (Class<?> c = t.getClass(); c != null && c != Object.class; c = c.getSuperclass()) {
            if (zincir.length() > 0) {
                zincir.append(" -> ");
            }
            zincir.append(c.getSimpleName());
        }
        String tur = (t instanceof Error) ? "ERROR (yakalanmaz)"
                   : (t instanceof RuntimeException) ? "UNCHECKED (denetlenmeyen)"
                   : "CHECKED (denetlenen)";
        // Alan genisligi hiyerarsideki EN UZUN sinif adina gore secilmistir
        // (ArrayIndexOutOfBoundsException = 30 karakter).
        System.out.println("  " + String.format("%-32s", t.getClass().getSimpleName())
                           + tur);
        System.out.println("      zincir: " + zincir);
    }

    // Denetlenen istisna firlatan metot: throws bildirimi ZORUNLU.
    static void denetlenenFirlat() throws java.io.IOException {
        throw new java.io.IOException("Dosya bulunamadi: notlar.txt");
    }

    // Denetlenmeyen istisna: throws bildirimi gerekmez.
    static void denetlenmeyenFirlat() {
        throw new IllegalArgumentException("Yas negatif olamaz: -3");
    }

    // Kontrolsuz ozyineleme -> StackOverflowError.
    static int sonsuzOzyineleme(int n) {
        return sonsuzOzyineleme(n + 1);
    }

    public static void main(String[] args) {
        System.out.println("=== (1) Uc dalin ornekleri ===");
        Throwable[] ornekler = {
            new ArithmeticException("/ by zero"),
            new NullPointerException("null referans"),
            new NumberFormatException("For input string: \"abc\""),
            new ArrayIndexOutOfBoundsException("Index 5 out of bounds for length 3"),
            new java.io.IOException("Dosya okunamadi"),
            new java.io.FileNotFoundException("veri.txt"),
            new InterruptedException("Bekleme kesildi"),
            new StackOverflowError(),
            new OutOfMemoryError("Java heap space"),
        };
        for (Throwable t : ornekler) {
            turuYaz(t);
        }

        System.out.println();
        System.out.println("=== (2) instanceof ile hiyerarsi dogrulamasi ===");
        Throwable nfe = new NumberFormatException("test");
        System.out.println("  NumberFormatException instanceof IllegalArgumentException : "
                           + (nfe instanceof IllegalArgumentException));
        System.out.println("  NumberFormatException instanceof RuntimeException         : "
                           + (nfe instanceof RuntimeException));
        System.out.println("  NumberFormatException instanceof Exception                : "
                           + (nfe instanceof Exception));
        System.out.println("  NumberFormatException instanceof Error                    : "
                           + (nfe instanceof Error));

        System.out.println();
        System.out.println("=== (3) Denetlenen istisna: derleyici zorlar ===");
        try {
            denetlenenFirlat();
        } catch (java.io.IOException e) {
            System.out.println("  Yakalandi: " + e.getMessage());
            System.out.println("  Bu try-catch OLMADAN program DERLENMEZDI.");
        }

        System.out.println();
        System.out.println("=== (4) Denetlenmeyen istisna: derleyici sessiz ===");
        try {
            denetlenmeyenFirlat();
        } catch (IllegalArgumentException e) {
            System.out.println("  Yakalandi: " + e.getMessage());
            System.out.println("  Bu try-catch OLMADAN da program DERLENIRDI.");
        }

        System.out.println();
        System.out.println("=== (5) Error: yakalanabilir ama yakalanMAmalidir ===");
        try {
            sonsuzOzyineleme(0);
        } catch (StackOverflowError e) {
            System.out.println("  " + e.getClass().getName() + " olustu.");
            System.out.println("  Yigin derinligi tukendi. Cozum yakalamak degil,");
            System.out.println("  ozyinelemenin taban durumunu yazmaktir.");
        }
    }
}
