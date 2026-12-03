/*
 * Ders   : Nesne Yonelimli Programlama
 * Hafta  : 11
 * Gorev  : Gorev 1 - Guvenli Hesap Makinesi
 * Amac   : Uc farkli hata turunu ozelden genele sirali catch bloklariyla
 *          ele almak ve finally blogunda deneme sayaci tutmak.
 */
public class Gorev1_GuvenliHesap {
    static int denenen = 0;
    static int basarili = 0;
    static int basarisiz = 0;

    static double hesapla(String islem) {
        String[] parcalar = islem.trim().split("\\s+");
        if (parcalar.length != 3) {
            throw new IllegalArgumentException("Bicim hatali (beklenen: 'a op b'): " + islem);
        }

        double a = Double.parseDouble(parcalar[0]);
        double b = Double.parseDouble(parcalar[2]);
        String op = parcalar[1];

        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    throw new ArithmeticException("Bolen sifir olamaz: " + islem);
                }
                return a / b;
            case "%":
                if (b == 0) {
                    throw new ArithmeticException("Mod sifir olamaz: " + islem);
                }
                return a % b;
            default:
                throw new IllegalArgumentException("Taninmayan operator: '" + op + "'");
        }
    }

    public static void main(String[] args) {
        String[] islemler = {
            "100 / 5",
            "12 + 30",
            "80 / 0",
            "9 ^ 2",
            "abc * 3",
            "45 - 17",
            "7 % 0",
            "144 / 12"
        };

        System.out.println("=== GUVENLI HESAP MAKINESI ===");
        for (String islem : islemler) {
            try {
                double sonuc = hesapla(islem);
                basarili++;
                System.out.printf("%-12s = %10.4f%n", islem, sonuc);
            } catch (ArithmeticException e) {
                basarisiz++;
                System.out.printf("%-12s ! ARITMETIK : %s%n", islem, e.getMessage());
            } catch (NumberFormatException e) {
                basarisiz++;
                System.out.printf("%-12s ! SAYI BICIM: %s%n", islem, e.getMessage());
            } catch (IllegalArgumentException e) {
                basarisiz++;
                System.out.printf("%-12s ! GECERSIZ  : %s%n", islem, e.getMessage());
            } finally {
                denenen++;
            }
        }

        System.out.println("-".repeat(46));
        System.out.println("=== RAPOR ===");
        System.out.println("Denenen     : " + denenen);
        System.out.println("Basarili    : " + basarili);
        System.out.println("Basarisiz   : " + basarisiz);
        double oran = 100.0 * basarili / denenen;
        System.out.printf("Basari orani: %%%.1f%n", oran);
        System.out.println("Hicbir hata programi durdurmadi; liste sonuna kadar islendi.");
    }
}