/*
 * Nesne Yonelimli Programlama - Hafta 12
 * Ornek 3: Metin dosyasindan okuma ve istatistik
 *
 * Amac: BufferedReader ile satir satir okuma dongusunun standart
 * kalibini gostermek; readLine() metodunun dosya sonunda null
 * dondurmesinin neden dongu kosulu olarak kullanildigini anlatmak.
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

public class DosyadanOku {

    static final String YOL = "veri/olcumler.txt";

    static void veriyiHazirla() throws IOException {
        new File("veri").mkdirs();
        try (PrintWriter pw = new PrintWriter(new FileWriter(YOL))) {
            pw.println("12.5");
            pw.println("18.0");
            pw.println("9.75");
            pw.println("21.25");
            pw.println("15.5");
        }
    }

    public static void main(String[] args) throws IOException {
        veriyiHazirla();

        int satirSayisi = 0;
        double toplam = 0.0;
        double enBuyuk = Double.NEGATIVE_INFINITY;
        double enKucuk = Double.POSITIVE_INFINITY;

        // Standart okuma kalibi: readLine() dosya sonunda null doner
        try (BufferedReader br = new BufferedReader(new FileReader(YOL))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                satirSayisi++;
                double d = Double.parseDouble(satir.trim());
                toplam += d;
                if (d > enBuyuk) enBuyuk = d;
                if (d < enKucuk) enKucuk = d;
                System.out.printf("  satir %d -> %6.2f%n", satirSayisi, d);
            }
        }

        System.out.println();
        System.out.println("Okunan satir sayisi : " + satirSayisi);
        System.out.printf("Toplam              : %.2f%n", toplam);
        System.out.printf("Ortalama            : %.2f%n", toplam / satirSayisi);
        System.out.printf("En buyuk / en kucuk : %.2f / %.2f%n", enBuyuk, enKucuk);
    }
}
