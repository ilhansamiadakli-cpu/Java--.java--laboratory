/*
 * Nesne Yonelimli Programlama - Hafta 12
 * Ornek 6: Ekleme (append) kipi
 *
 * Amac: FileWriter'in ikinci parametresinin dosyanin uzerine yazmak
 * ile sonuna eklemek arasindaki farki belirledigini gostermek.
 * Bu tek boolean, silinen bir gunluk dosyasi ile buyuyen bir gunluk
 * dosyasi arasindaki farktir.
 */
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LogYazici {

    static final String YOL = "veri/uygulama.log";

    /** ekle=false ise dosya sifirlanir, ekle=true ise sonuna yazilir. */
    static void kaydet(String seviye, String ileti, boolean ekle) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(YOL, ekle))) {
            bw.write("[" + seviye + "] " + ileti);
            bw.newLine();
        }
    }

    static void dosyayiGoster(String basyazi) throws IOException {
        System.out.println(basyazi);
        List<String> satirlar = Files.readAllLines(Path.of(YOL), StandardCharsets.UTF_8);
        if (satirlar.isEmpty()) {
            System.out.println("  (dosya bos)");
        }
        for (String s : satirlar) {
            System.out.println("  " + s);
        }
        System.out.println("  toplam " + satirlar.size() + " satir");
        System.out.println();
    }

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("veri"));
        Files.deleteIfExists(Path.of(YOL));

        // Uc kayit, hepsi ekleme kipinde
        kaydet("BILGI", "Uygulama basladi", true);
        kaydet("BILGI", "Yapilandirma okundu", true);
        kaydet("UYARI", "Onbellek bos", true);
        dosyayiGoster("Ekleme kipi (ekle = true) ile uc kayit:");

        // Dorduncu kayit ustune yazma kipinde: onceki uc satir silinir
        kaydet("HATA", "Baglanti koptu", false);
        dosyayiGoster("Ustune yazma kipi (ekle = false) sonrasi:");

        System.out.println("Sonuc: tek bir boolean, gunlugun birikmesi ile");
        System.out.println("silinmesi arasindaki farki belirler.");
    }
}
