/*
 * Nesne Yonelimli Programlama - Hafta 10
 * Ders Ornegi 9: Islevsel arayuz ve lambda'ya kisa bakis.
 *
 * Amac: TEK soyut metodu olan bir arayuze "islevsel arayuz" (functional
 *       interface) denir. Boyle bir arayuzun gerceklestirmesi lambda ile
 *       tek satirda yazilabilir. Bu, Hafta 14'te gorecegimiz Strategy
 *       deseninin hafif surumudur.
 *
 *       @FunctionalInterface anotasyonu zorunlu degildir; ama yazarsak
 *       derleyici arayuzde ikinci bir soyut metot belirdiginde uyarir.
 *       default ve static metotlar sayilmaz - istedigimiz kadar olabilir.
 */

@FunctionalInterface
interface Indirim {

    double uygula(double tutar);       // TEK soyut metot

    default Indirim sonra(Indirim digeri) {     // zincirleme
        return t -> digeri.uygula(this.uygula(t));
    }

    static Indirim yok() {
        return t -> t;
    }
}

public class IslevselArayuzDemo {

    public static void main(String[] args) {
        double tutar = 1000.0;

        System.out.println("=== 1) Ayni arayuz, uc yazim bicimi ===");

        // (a) Isimli sinif
        Indirim a = new YuzdeIndirim(10);
        // (b) Isimsiz (anonim) sinif
        Indirim b = new Indirim() {
            @Override
            public double uygula(double t) {
                return t - 50.0;
            }
        };
        // (c) Lambda
        Indirim c = t -> t * 0.8;

        System.out.println("  isimli sinif  (yuzde 10) : " + a.uygula(tutar));
        System.out.println("  anonim sinif  (-50 TL)   : " + b.uygula(tutar));
        System.out.println("  lambda        (yuzde 20) : " + c.uygula(tutar));

        System.out.println();
        System.out.println("=== 2) Davranisi PARAMETRE olarak gecmek ===");
        System.out.println("  kasa(1000, yuzde 10)     : " + kasa(tutar, a));
        System.out.println("  kasa(1000, lambda -100)  : " + kasa(tutar, t -> t - 100));
        System.out.println("  kasa(1000, Indirim.yok()): " + kasa(tutar, Indirim.yok()));

        System.out.println();
        System.out.println("=== 3) default metotla zincirleme ===");
        Indirim kampanya = a.sonra(t -> t - 25.0);
        System.out.println("  once yuzde 10, sonra -25 : " + kampanya.uygula(tutar));

        System.out.println();
        System.out.println("=== 4) Indirim dizisi uzerinde dolasmak ===");
        Indirim[] secenekler = { Indirim.yok(), a, c, kampanya };
        String[] adlar = { "indirim yok", "yuzde 10", "yuzde 20", "kampanya" };
        for (int i = 0; i < secenekler.length; i++) {
            System.out.println(String.format("  %-12s -> %8.2f", adlar[i],
                                             secenekler[i].uygula(tutar)));
        }

        System.out.println();
        System.out.println("=== 5) Lambda bir NESNEDIR ===");
        System.out.println("  c bir Indirim mi? " + (c instanceof Indirim));
        System.out.println("  Lambda, arayuzu gerceklestiren bir nesnenin");
        System.out.println("  kisa yazilisidir; sihir degildir.");
    }

    // Metot, DAVRANISI disaridan aliyor. Kasa hangi indirimi bilmiyor.
    static double kasa(double tutar, Indirim indirim) {
        return indirim.uygula(tutar);
    }
}

class YuzdeIndirim implements Indirim {

    private final double yuzde;

    YuzdeIndirim(double yuzde) {
        this.yuzde = yuzde;
    }

    @Override
    public double uygula(double tutar) {
        return tutar * (100 - yuzde) / 100;
    }
}
