/*
 * Nesne Yonelimli Programlama - Hafta 12
 * Ornek 9: Dosya islemlerinde istisna yonetimi
 *
 * Amac: Hafta 11'de ogrenilen try-catch-finally ve try-with-resources
 * yapilarinin dosya G/C'de neden zorunlu oldugunu gostermek.
 * IOException denetlenen (checked) bir istisnadir: derleyici
 * ele alinmasini zorunlu kilar.
 */
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class DosyaIstisnalari {

    static void bolum(String baslik) {
        System.out.println();
        System.out.println("--- " + baslik + " ---");
    }

    // A) Olmayan dosya: FileNotFoundException (IOException'in alt turu)
    static void olmayanDosya() {
        try (BufferedReader br = new BufferedReader(new FileReader("veri/yok.txt"))) {
            System.out.println(br.readLine());
        } catch (FileNotFoundException e) {
            System.out.println("FileNotFoundException yakalandi");
            System.out.println("  Ileti: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Genel IOException: " + e.getMessage());
        }
    }

    // B) NIO tarafinin karsiligi: NoSuchFileException
    static void nioOlmayanDosya() {
        try {
            Files.readAllLines(Path.of("veri", "yok.txt"), StandardCharsets.UTF_8);
        } catch (NoSuchFileException e) {
            System.out.println("NoSuchFileException yakalandi");
            System.out.println("  Eksik dosya: " + e.getFile());
        } catch (IOException e) {
            System.out.println("Genel IOException: " + e.getMessage());
        }
    }

    // C) Bozuk kodlama: MalformedInputException
    static void bozukKodlama() throws IOException {
        Files.createDirectories(Path.of("veri"));
        Path yol = Path.of("veri", "bozuk.bin");
        Files.write(yol, new byte[]{(byte) 0xC3, (byte) 0x28, (byte) 0xA0});
        try {
            Files.readAllLines(yol, StandardCharsets.UTF_8);
            System.out.println("Okundu (beklenmiyordu)");
        } catch (MalformedInputException e) {
            System.out.println("MalformedInputException yakalandi");
            System.out.println("  Bayt dizisi UTF-8 kurallarina uymuyor.");
        }
    }

    // D) finally her durumda calisir; kaynak try-with-resources ile kapanir
    static int satirSay(String yol) {
        int n = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(yol))) {
            while (br.readLine() != null) n++;
            return n;
        } catch (IOException e) {
            System.out.println("  Okuma basarisiz: " + e.getClass().getSimpleName());
            return -1;
        } finally {
            System.out.println("  finally: sayim denemesi bitti (" + yol + ")");
        }
    }

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("veri"));
        Files.write(Path.of("veri", "var.txt"),
                java.util.List.of("bir", "iki", "uc"), StandardCharsets.UTF_8);

        bolum("A) java.io: olmayan dosya");
        olmayanDosya();

        bolum("B) java.nio: olmayan dosya");
        nioOlmayanDosya();

        bolum("C) Bozuk UTF-8 baytlari");
        bozukKodlama();

        bolum("D) finally her iki yolda da calisir");
        System.out.println("  Var olan dosya  -> " + satirSay("veri/var.txt") + " satir");
        System.out.println("  Olmayan dosya   -> " + satirSay("veri/yok.txt") + " satir");
    }
}
