/*
 * Nesne Yonelimli Programlama - Hafta 12
 * Ornek 7: Karakter kodlamasi ve Turkce harf sorunu
 *
 * Amac: Ayni bayt dizisinin farkli kodlamalarla farkli metinlere
 * cozuldugunu gostermek. Kaynak dosyada Turkce karakter kullanilmaz;
 * harfler Unicode kacis dizileriyle (backslash-u) yazilir.
 */
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class KodlamaOrnegi {

    // Kaynakta ASCII, bellekte Turkce: "Ogrenci sayisi: 42 - Sinif gecti"
    static final String METIN =
            "\u00D6\u011Frenci say\u0131s\u0131: 42 - S\u0131n\u0131f ge\u00E7ti";

    static void baytlariYaz(String etiket, byte[] b, int adet) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Math.min(adet, b.length); i++) {
            sb.append(String.format("%02X ", b[i]));
        }
        System.out.printf("  %-12s %s...%n", etiket, sb.toString());
    }

    public static void main(String[] args) throws IOException {
        Path klasor = Path.of("veri");
        Files.createDirectories(klasor);

        System.out.println("Bellekteki metin : " + METIN);
        System.out.println("Karakter sayisi  : " + METIN.length());
        System.out.println();

        byte[] utf8 = METIN.getBytes(StandardCharsets.UTF_8);
        byte[] latin1 = METIN.getBytes(StandardCharsets.ISO_8859_1);
        System.out.println("Ayni metnin bayt karsiliklari:");
        System.out.println("  UTF-8 uzunluk      : " + utf8.length + " bayt");
        System.out.println("  ISO-8859-1 uzunluk : " + latin1.length + " bayt");
        baytlariYaz("UTF-8", utf8, 8);
        baytlariYaz("ISO-8859-1", latin1, 8);
        System.out.println();

        // UTF-8 ile yaz
        Path dosya = klasor.resolve("kodlama.txt");
        Files.write(dosya, List.of(METIN), StandardCharsets.UTF_8);
        System.out.println("Dosya UTF-8 ile yazildi: " + Files.size(dosya) + " bayt");
        System.out.println();

        // Dogru ve yanlis kodlamayla oku
        String dogru = Files.readAllLines(dosya, StandardCharsets.UTF_8).get(0);
        String yanlis = Files.readAllLines(dosya, StandardCharsets.ISO_8859_1).get(0);
        System.out.println("UTF-8 ile okundu (dogru)      : " + dogru);
        System.out.println("ISO-8859-1 ile okundu (yanlis): " + yanlis);
        System.out.println();
        System.out.println("Esit mi                       : " + dogru.equals(METIN));
        System.out.println("Platform varsayilan kodlamasi : " + Charset.defaultCharset());
        System.out.println();
        System.out.println("Kural: yazarken ve okurken kodlama ACIKCA belirtilmelidir.");
    }
}
