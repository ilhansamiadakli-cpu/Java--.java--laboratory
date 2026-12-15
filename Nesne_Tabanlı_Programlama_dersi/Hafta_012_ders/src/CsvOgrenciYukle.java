/*
 * Nesne Yonelimli Programlama - Hafta 12
 * Ornek 5b: CSV dosyasindan nesne listesi kurma
 *
 * Amac: Dosya okumanin gercek amacini gostermek. Amac satir basmak
 * degil, diskteki metni nesnelere donusturup is mantigini nesneler
 * uzerinde calistirmaktir. Bozuk satirlar programi durdurmaz;
 * sayilir ve raporlanir (Hafta 11, Bolum 8).
 */
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvOgrenciYukle {

    static final Path YOL = Path.of("veri", "ogrenciler.csv");

    static void veriyiHazirla() throws IOException {
        Files.createDirectories(YOL.getParent());
        List<String> satirlar = new ArrayList<>();
        satirlar.add("numara;ad;bolum;ortalama");
        satirlar.add("101;Ayse Yilmaz;Yazilim;3.42");
        satirlar.add("102;Mehmet Demir;Yazilim;1.85");
        satirlar.add("103;Zeynep Kaya;Elektrik;2.90");
        satirlar.add("104;BOZUK SATIR");                 // 4 alan yok
        satirlar.add("105;Can Ozturk;Yazilim;3.05");
        satirlar.add("");                                 // bos satir
        satirlar.add("106;Elif Sahin;Elektrik;2.10");
        Files.write(YOL, satirlar, StandardCharsets.UTF_8);
    }

    static List<Ogrenci> yukle(Path yol) throws IOException {
        List<Ogrenci> liste = new ArrayList<>();
        List<String> satirlar = Files.readAllLines(yol, StandardCharsets.UTF_8);
        int atlanan = 0;
        for (int i = 0; i < satirlar.size(); i++) {
            String satir = satirlar.get(i).trim();
            if (i == 0 || satir.isEmpty()) continue;      // baslik ve bos satir
            try {
                liste.add(Ogrenci.ayristir(satir));
            } catch (IllegalArgumentException e) {
                atlanan++;
                System.out.println("  ! satir " + (i + 1) + " atlandi: " + e.getMessage());
            }
        }
        System.out.println("  Yuklenen: " + liste.size() + " kayit, atlanan: " + atlanan);
        return liste;
    }

    public static void main(String[] args) throws IOException {
        veriyiHazirla();

        System.out.println("CSV yukleniyor: " + YOL);
        List<Ogrenci> ogrenciler = yukle(YOL);

        System.out.println();
        System.out.println("Kayitlar:");
        for (Ogrenci o : ogrenciler) {
            System.out.println("  " + o + (o.gecerMi() ? "  gecti" : "  kaldi"));
        }

        double toplam = 0;
        int yazilim = 0;
        for (Ogrenci o : ogrenciler) {
            toplam += o.getOrtalama();
            if (o.getBolum().equals("Yazilim")) yazilim++;
        }
        System.out.println();
        System.out.printf("Genel ortalama       : %.3f%n", toplam / ogrenciler.size());
        System.out.println("Yazilim bolumu sayisi: " + yazilim);

        // Nesneler tekrar dosyaya yazilabilir: donusum cift yonludur
        Path cikti = Path.of("veri", "gecenler.csv");
        List<String> gecenler = new ArrayList<>();
        for (Ogrenci o : ogrenciler) {
            if (o.gecerMi()) gecenler.add(o.csvSatiri());
        }
        Files.write(cikti, gecenler, StandardCharsets.UTF_8);
        System.out.println("Gecenler yazildi     : " + cikti + " (" + gecenler.size() + " satir)");
    }
}
