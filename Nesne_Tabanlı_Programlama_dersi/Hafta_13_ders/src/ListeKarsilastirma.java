/*
 * Nesne Yonelimli Programlama - Hafta 13
 * Ornek 4: ArrayList ile LinkedList arasindaki secim
 *
 * Amac: Iki gerceklemenin AYNI arayuzu (List) sundugunu, ancak
 * maliyet profillerinin taban tabana zit oldugunu olcumle gostermek.
 *   - ArrayList  : arka planda dizi  -> get() hizli, basa ekleme yavas
 *   - LinkedList : cift yonlu zincir -> basa ekleme hizli, get() yavas
 *
 * UYARI: Asagidaki milisaniye degerleri DONANIMA BAGLIDIR. Onemli olan
 * mutlak sayilar degil, iki sutun arasindaki BUYUKLUK FARKIDIR.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListeKarsilastirma {

    static final int N = 60000;

    /* Listenin BASINA N eleman ekler. */
    static long basaEkle(List<Integer> liste) {
        long t0 = System.nanoTime();
        for (int i = 0; i < N; i++) {
            liste.add(0, i);
        }
        return (System.nanoTime() - t0) / 1_000_000;
    }

    /* Rastgele indislerle get() cagirir. */
    static long indisleErisim(List<Integer> liste) {
        long t0 = System.nanoTime();
        long toplam = 0;
        for (int tur = 0; tur < 20; tur++) {
            for (int i = 0; i < liste.size(); i += 500) {
                toplam += liste.get(i);
            }
        }
        long sure = (System.nanoTime() - t0) / 1_000_000;
        if (toplam < 0) System.out.println("olmaz");   // eniyileyiciyi engelle
        return sure;
    }

    /* Sona ekleme: ikisi de hizlidir. */
    static long sonaEkle(List<Integer> liste) {
        long t0 = System.nanoTime();
        for (int i = 0; i < N; i++) {
            liste.add(i);
        }
        return (System.nanoTime() - t0) / 1_000_000;
    }

    public static void main(String[] args) {
        System.out.println("Ayni arayuz, iki gerceklemenin ic yapisi farkli.");
        System.out.println("Eleman sayisi N = " + N);
        System.out.println();

        List<Integer> al1 = new ArrayList<>();
        List<Integer> ll1 = new LinkedList<>();
        long a1 = sonaEkle(al1);
        long l1 = sonaEkle(ll1);

        List<Integer> al2 = new ArrayList<>();
        List<Integer> ll2 = new LinkedList<>();
        long a2 = basaEkle(al2);
        long l2 = basaEkle(ll2);

        long a3 = indisleErisim(al1);
        long l3 = indisleErisim(ll1);

        System.out.printf("%-24s %12s %12s   %s%n",
                "islem", "ArrayList", "LinkedList", "beklenen kazanan");
        System.out.println("-".repeat(70));
        System.out.printf("%-24s %10d ms %10d ms   %s%n",
                "sona ekleme  add(e)", a1, l1, "berabere (O(1))");
        System.out.printf("%-24s %10d ms %10d ms   %s%n",
                "basa ekleme  add(0,e)", a2, l2, "LinkedList");
        System.out.printf("%-24s %10d ms %10d ms   %s%n",
                "indisle erisim get(i)", a3, l3, "ArrayList");
        System.out.println("-".repeat(70));
        System.out.println();
        System.out.println("Kural: bilmediginiz durumda ArrayList secin.");
        System.out.println("LinkedList yalnizca bas/son ekleme-silme agirlikli");
        System.out.println("is yuklerinde ve indisle erisim yokken kazanir.");
    }
}
