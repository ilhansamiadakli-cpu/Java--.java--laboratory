/*
 * Ders   : Nesne Yonelimli Programlama
 * Hafta  : 11
 * Gorev  : Gorev 2 - Girdi Dogrulama Dongusu
 * Amac   : Bicim hatalarini istisnayla, anlam hatalarini kosulla ayirmak,
 *          akis sonunu yonetmek ve Scanner kaynagini try-with-resources ile acmak.
 */

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Gorev2_GirdiDogrulama {

    static class Ogrenci {
        private final long numara;
        private final String ad;
        private final int not;

        public Ogrenci(long numara, String ad, int not) {
            this.numara = numara;
            this.ad = ad;
            this.not = not;
        }

        public String harf() {
            if (not >= 90) return "AA";
            if (not >= 80) return "BA";
            if (not >= 70) return "BB";
            if (not >= 60) return "CB";
            if (not >= 50) return "CC";
            return "FF";
        }

        @Override
        public String toString() {
            return String.format("Ogrenci [%d, %s, not=%d (%s)]", numara, ad, not, harf());
        }
    }

    static String token(Scanner sc, String istem) {
        System.out.print(istem);
        if (!sc.hasNext()) {
            System.out.println("<girdi yok>");
            throw new NoSuchElementException("Girdi akisi beklenmedik bicimde bitti");
        }
        String t = sc.next();
        System.out.println(t);
        return t;
    }

    static long numaraOku(Scanner sc) {
        while (true) {
            String ham = token(sc, "Ogrenci numarasi (9 hane): ");
            long n;
            try {
                n = Long.parseLong(ham);
            } catch (NumberFormatException e) {
                System.out.println("  -> Yalnizca rakam giriniz: '" + ham + "'");
                continue;
            }

            if (ham.length() != 9) {
                System.out.println("  -> Numara tam 9 haneli olmalidir (" + ham.length() + " hane girildi).");
                continue;
            }
            return n;
        }
    }

    static String adOku(Scanner sc) {
        while (true) {
            String ham = token(sc, "Ad (en az 2 karakter): ");
            if (ham.length() < 2) {
                System.out.println("  -> Ad en az 2 karakter olmalidir.");
                continue;
            }
            if (ham.matches(".*\\d.*")) {
                System.out.println("  -> Ad rakam iceremez: '" + ham + "'");
                continue;
            }
            return ham;
        }
    }

    static int notOku(Scanner sc) {
        while (true) {
            String ham = token(sc, "Not (0-100): ");
            int not;
            try {
                not = Integer.parseInt(ham);
            } catch (NumberFormatException e) {
                System.out.println("  -> Sayi degil: '" + ham + "'");
                continue;
            }

            if (not < 0 || not > 100) {
                System.out.println("  -> Aralik disi: " + not + ". 0 ile 100 arasi olmali.");
                continue;
            }
            return not;
        }
    }

    public static void main(String[] args) {
        // 1. senaryo - tam kayit: numara, ad ve not sirayla okunur
        String girdi = "12A456789 1234 385110042 "
                     + "A 12Mehmet Zeynep "
                     + "abc 150 -4 88";

        System.out.println("=== OGRENCI KAYIT FORMU ===");
        try (Scanner sc = new Scanner(girdi)) {
            long numara = numaraOku(sc);
            String ad = adOku(sc);
            int not = notOku(sc);
            Ogrenci ogrenci = new Ogrenci(numara, ad, not);
            System.out.println("KAYIT OLUSTURULDU");
            System.out.println(ogrenci);
        } catch (NoSuchElementException e) {
            System.out.println("KAYIT IPTAL: " + e.getMessage());
        }

        // 2. senaryo - akis erken biter: yalnizca notOku cagrilir
        String kisaGirdi = "abc 200";
        System.out.println("\n=== AKIS ERKEN BITERSE ===");
        try (Scanner sc = new Scanner(kisaGirdi)) {
            notOku(sc);
        } catch (NoSuchElementException e) {
            System.out.println("Son savunma calisti -> " + e.getMessage());
        }
    }
}