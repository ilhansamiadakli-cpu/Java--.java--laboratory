/*
 * Nesne Yonelimli Programlama - Hafta 12
 * Ornek 8: Tamponlamanin (buffering) etkisi
 *
 * Amac: BufferedWriter'in neden bir "sus" degil, olculebilir bir
 * kazanc oldugunu gostermek. Ayni 50000 satir once tamponsuz,
 * sonra tamponlu yazilir ve gecen sure karsilastirilir.
 * Sureler donanima gore degisir; onemli olan buyukluk mertebesidir.
 */
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class TamponlamaEtkisi {

    static final int SATIR = 50000;

    static long yaz(Writer w, String yol) throws IOException {
        long baslangic = System.nanoTime();
        try (Writer kapanan = w) {
            for (int i = 1; i <= SATIR; i++) {
                kapanan.write("satir " + i + "\n");
            }
        }
        return (System.nanoTime() - baslangic) / 1_000_000;   // milisaniye
    }

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("veri"));
        String yolA = "veri/tamponsuz.txt";
        String yolB = "veri/tamponlu.txt";

        long a = yaz(new FileWriter(yolA), yolA);
        long b = yaz(new BufferedWriter(new FileWriter(yolB)), yolB);

        System.out.println("Yazilan satir sayisi : " + SATIR);
        System.out.println();
        System.out.printf("  Tamponsuz (FileWriter)                 : %5d ms%n", a);
        System.out.printf("  Tamponlu  (BufferedWriter + FileWriter): %5d ms%n", b);
        System.out.println();
        System.out.println("Dosya boyutlari (ayni olmalidir):");
        System.out.println("  tamponsuz.txt : " + Files.size(Path.of(yolA)) + " bayt");
        System.out.println("  tamponlu.txt  : " + Files.size(Path.of(yolB)) + " bayt");
        System.out.println();
        System.out.println("Icerik ozdes, maliyet farkli. Tampon, cok sayida kucuk");
        System.out.println("yazma islemini az sayida buyuk isleme donusturur.");
    }
}
