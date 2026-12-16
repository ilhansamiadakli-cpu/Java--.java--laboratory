/*
 * Nesne Yonelimli Programlama - Hafta 12
 * Ornek 1: Kalicilik problemi (motivasyon)
 *
 * Amac: Verinin kaynak kodun icine gomulmesinin neden kabul edilemez
 * oldugunu somut olarak gostermek. Bu programdaki not listesini
 * degistirmek icin kaynagi acmak, derlemek ve yeniden dagitmak gerekir.
 * Programin kendi urettigi hicbir sonuc bir sonraki calismaya aktarilmaz.
 */
public class GomuluVeri {

    // Veri kaynak kodun icinde: degistirmek = yeniden derlemek
    private static final String[] ADLAR = {"Ayse", "Mehmet", "Zeynep", "Can"};
    private static final int[] NOTLAR = {85, 62, 91, 47};

    private static int calismaSayisi = 0;   // her calismada sifirdan baslar

    public static void main(String[] args) {
        calismaSayisi++;
        System.out.println("Program calisma sayisi (bellekte): " + calismaSayisi);
        System.out.println();

        System.out.println("Ogrenci notlari (kaynak koda gomulu):");
        int toplam = 0;
        for (int i = 0; i < ADLAR.length; i++) {
            System.out.printf("  %-10s %3d%n", ADLAR[i], NOTLAR[i]);
            toplam += NOTLAR[i];
        }
        System.out.printf("  Ortalama : %.2f%n", (double) toplam / ADLAR.length);

        System.out.println();
        System.out.println("Yeni bir ogrenci eklemek icin ne gerekiyor?");
        System.out.println("  1. Kaynak dosyayi ac");
        System.out.println("  2. ADLAR ve NOTLAR dizilerini duzenle");
        System.out.println("  3. Yeniden derle");
        System.out.println("  4. Yeniden dagit");
        System.out.println();
        System.out.println("Program kapandiginda bellekteki her sey kaybolur.");
        System.out.println("Bir sonraki calismada calismaSayisi yine 1 olacaktir.");
    }
}
