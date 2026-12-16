/*
 * Nesne Yonelimli Programlama - Hafta 12
 * Ornek 2: Metin dosyasina yazma
 *
 * Amac: FileWriter, BufferedWriter ve PrintWriter katmanlarini
 * uc ayri yontemle gosterip aralarindaki farki ortaya koymak.
 * Tum yazicilar try-with-resources ile acilir (Hafta 11, Bolum 7).
 */
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;

public class DosyayaYaz {

    static final String KLASOR = "veri";

    // Yontem 1: ciplak FileWriter - her write() dogrudan diske gider
    static void ciplakYazici(String yol) throws IOException {
        try (FileWriter fw = new FileWriter(yol)) {
            fw.write("Ayse;85\n");
            fw.write("Mehmet;62\n");
            fw.write("Zeynep;91\n");
        }
        System.out.println("[1] FileWriter ile yazildi   -> " + yol);
    }

    // Yontem 2: BufferedWriter - araya tampon girer, newLine() tasinabilir
    static void tamponluYazici(String yol) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(yol))) {
            bw.write("Ayse;85");   bw.newLine();
            bw.write("Mehmet;62"); bw.newLine();
            bw.write("Zeynep;91"); bw.newLine();
        }
        System.out.println("[2] BufferedWriter ile yazildi -> " + yol);
    }

    // Yontem 3: PrintWriter - println/printf gibi tanidik bicimleme
    static void bicimliYazici(String yol) throws IOException {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(yol)))) {
            pw.println("ad;not");
            pw.printf("%s;%d%n", "Ayse", 85);
            pw.printf("%s;%d%n", "Mehmet", 62);
            pw.printf("%s;%d%n", "Zeynep", 91);
        }
        System.out.println("[3] PrintWriter ile yazildi  -> " + yol);
    }

    public static void main(String[] args) throws IOException {
        new File(KLASOR).mkdirs();

        ciplakYazici(KLASOR + "/notlar_fw.txt");
        tamponluYazici(KLASOR + "/notlar_bw.txt");
        bicimliYazici(KLASOR + "/notlar_pw.txt");

        System.out.println();
        System.out.println("Uc dosyanin boyutlari:");
        String[] adlar = {"notlar_fw.txt", "notlar_bw.txt", "notlar_pw.txt"};
        for (String ad : adlar) {
            File f = new File(KLASOR, ad);
            System.out.printf("  %-14s %s  %3d bayt%n",
                    ad, f.exists() ? "var" : "yok", f.length());
        }
        System.out.println();
        System.out.println("PrintWriter dosyasi baslik satiri tasidigi icin daha buyuktur.");
    }
}
