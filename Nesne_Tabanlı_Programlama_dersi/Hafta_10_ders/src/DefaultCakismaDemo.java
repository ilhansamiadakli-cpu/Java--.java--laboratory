/*
 * Nesne Yonelimli Programlama - Hafta 10
 * Ders Ornegi 5: default metot cakismasi ve cozum kurallari.
 *
 * Amac: default metotlar arayuzlere govde getirdigi icin, Hafta 07'de
 *       goruldugu gibi bir "elmas" olustugunda hangi govdenin calisacagi
 *       sorusu yeniden dogar. Java bunu UC KURALLA cozer:
 *
 *         KURAL 1 (Sinif kazanir): Sinif hiyerarsisinden gelen somut metot,
 *                 arayuzden gelen default metodu her zaman yener.
 *         KURAL 2 (Ozel arayuz kazanir): Iki arayuzden biri digerini
 *                 extends ediyorsa, alttaki (daha ozel) arayuz kazanir.
 *         KURAL 3 (Kardes arayuzler -> DERLEME HATASI): Aralarinda miras
 *                 iliskisi olmayan iki arayuz ayni imzali default metot
 *                 sunuyorsa, sinif metodu EZMEK ZORUNDADIR. Secimini
 *                 Arayuz.super.metot() bicimiyle belirtir.
 */

interface Sesli {
    default String selam() {
        return "Sesli: merhaba";
    }
}

interface Gorsel {
    default String selam() {
        return "Gorsel: merhaba";
    }
}

// KURAL 3: Sesli ve Gorsel kardestir; ikisi de selam() sunuyor.
// Bu sinif selam() ezmezse su derleme hatasini alir:
//   Duplicate default methods named selam ... are inherited
class Bildirim implements Sesli, Gorsel {

    @Override
    public String selam() {
        // Arayuz.super.metot() ile hangi govdeyi istedigimizi soyluyoruz.
        return Sesli.super.selam() + " + " + Gorsel.super.selam();
    }

    public String yalnizSesli() {
        return Sesli.super.selam();
    }
}

// KURAL 2: OzelSesli, Sesli'yi extends eder; daha OZEL olan kazanir.
interface OzelSesli extends Sesli {
    @Override
    default String selam() {
        return "OzelSesli: merhaba (Sesli'yi ezdi)";
    }
}

class Zil implements Sesli, OzelSesli {
    // Hicbir sey yazmadik. Derleyici OzelSesli'yi secer.
}

// KURAL 1: Sinifin somut metodu arayuzun default metodunu yener.
class TemelSelamlayici {
    public String selam() {
        return "TemelSelamlayici: merhaba (SINIF kazandi)";
    }
}

class Melez extends TemelSelamlayici implements Sesli {
    // Sinif hiyerarsisinden gelen selam() kazanir; Sesli'nin default'u susar.
}

public class DefaultCakismaDemo {

    public static void main(String[] args) {
        System.out.println("=== KURAL 3: Kardes arayuzler, acik secim ===");
        Bildirim b = new Bildirim();
        System.out.println("  b.selam()       = " + b.selam());
        System.out.println("  b.yalnizSesli() = " + b.yalnizSesli());
        System.out.println("  Sinif ezmeseydi DERLENMEZDI.");

        System.out.println();
        System.out.println("=== KURAL 2: Daha ozel arayuz kazanir ===");
        Zil z = new Zil();
        System.out.println("  z.selam() = " + z.selam());
        System.out.println("  Zil hicbir sey yazmadi; OzelSesli otomatik secildi.");

        System.out.println();
        System.out.println("=== KURAL 1: Sinif arayuzu yener ===");
        Melez m = new Melez();
        System.out.println("  m.selam() = " + m.selam());
        System.out.println("  Sesli.selam() default'u devre disi kaldi.");

        System.out.println();
        System.out.println("=== Ayni nesne, uc referans turu, TEK govde ===");
        Sesli  s1 = b;
        Gorsel g1 = b;
        System.out.println("  ((Sesli) b).selam()  = " + s1.selam());
        System.out.println("  ((Gorsel) b).selam() = " + g1.selam());
        System.out.println("  Referans turu degisti, calisan govde degismedi:");
        System.out.println("  dinamik baglama nesneye bakar (Hafta 09).");
    }
}
