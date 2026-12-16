/*
 * Nesne Yonelimli Programlama - Hafta 12
 * Ornek 4: Path ve Files (NIO.2) API'si
 *
 * Amac: java.io.File tabanli klasik yaklasimin yerine gecen
 * java.nio.file.Path + Files yardimci sinifini tanitmak.
 * Kisa isler icin tek satirlik cozumler sunar.
 */
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FilesApiDemo {

    public static void main(String[] args) throws IOException {
        Path klasor = Path.of("veri");
        Files.createDirectories(klasor);
        Path dosya = klasor.resolve("sehirler.txt");

        // 1) Tum listeyi tek cagriyla yaz
        List<String> sehirler = new ArrayList<>();
        sehirler.add("Trabzon");
        sehirler.add("Rize");
        sehirler.add("Giresun");
        sehirler.add("Ordu");
        Files.write(dosya, sehirler, StandardCharsets.UTF_8);
        System.out.println("Yazildi : " + dosya);

        // 2) Yol bilgileri
        System.out.println();
        System.out.println("Dosya adi     : " + dosya.getFileName());
        System.out.println("Ust klasor    : " + dosya.getParent());
        System.out.println("Mutlak mi     : " + dosya.isAbsolute());
        System.out.println("Var mi        : " + Files.exists(dosya));
        System.out.println("Boyut (bayt)  : " + Files.size(dosya));
        System.out.println("Okunabilir mi : " + Files.isReadable(dosya));

        // 3) Tum satirlari tek cagriyla oku
        System.out.println();
        List<String> okunan = Files.readAllLines(dosya, StandardCharsets.UTF_8);
        System.out.println("Okunan satir sayisi: " + okunan.size());
        for (int i = 0; i < okunan.size(); i++) {
            System.out.printf("  [%d] %s%n", i, okunan.get(i));
        }

        // 4) Kopyalama ve silme
        Path kopya = klasor.resolve("sehirler_yedek.txt");
        Files.deleteIfExists(kopya);
        Files.copy(dosya, kopya);
        System.out.println();
        System.out.println("Kopya olusturuldu : " + Files.exists(kopya));
        Files.delete(kopya);
        System.out.println("Kopya silindi     : " + !Files.exists(kopya));
    }
}
