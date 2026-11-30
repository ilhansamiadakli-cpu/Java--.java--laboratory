/*
 * Nesne Yonelimli Programlama - Hafta 10
 * Ders Ornegi 3: Bir arayuzun dort uye turu.
 *
 * Amac: interface'in yalnizca "govdesiz metot listesi" olmadigini gostermek.
 *       Java 8'den beri bir arayuz su dort seyi barindirabilir:
 *
 *         1. soyut metot   -> govdesiz, gerceklestiren sinif yazmak zorunda
 *         2. sabit alan    -> ortuk olarak public static final
 *         3. default metot -> govdeli, gerceklestiren sinif isterse ezer
 *         4. static metot  -> arayuzun kendisine ait yardimci
 *
 *       Arayuz "NE yapilabilecegini" soyler, "NASIL" yapilacagini degil.
 *       Soyut sinifin aksine ALAN DURUMU (state) tutamaz: sabitler disinda
 *       ornek degiskeni bulunduramaz.
 */
public interface Cizilebilir {

    // 2. SABIT: public static final ortuktur, yazilmasi gereksizdir.
    String VARSAYILAN_KARAKTER = "*";
    int EN_BUYUK_GENISLIK = 40;

    // 1. SOYUT METOT: gerceklestiren her sinif bunu yazmak zorundadir.
    String ciz(String karakter);

    int genislik();

    // 3. DEFAULT METOT: govdesi arayuzde. Gerceklestiren sinif yazmak
    //    zorunda degildir; hazir davranisi devralir. Java 8'de arayuze
    //    geriye donuk uyumu bozmadan metot eklemek icin getirilmistir.
    default String ciz() {
        return ciz(VARSAYILAN_KARAKTER);
    }

    default String etiketliCiz() {
        return String.format("%-10s | %s", etiket(), ciz());
    }

    default String etiket() {
        return "cizim";
    }

    // 4. STATIC METOT: arayuzun kendisine aittir, Cizilebilir.gecerli(...)
    //    biciminde cagrilir. Gerceklestiren siniflara MIRAS KALMAZ.
    static boolean gecerliGenislik(int g) {
        return g > 0 && g <= EN_BUYUK_GENISLIK;
    }

    static String cerceve(int g) {
        return "+" + "-".repeat(Math.max(0, g)) + "+";
    }
}
