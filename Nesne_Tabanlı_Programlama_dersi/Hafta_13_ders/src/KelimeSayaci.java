/*
 * Nesne Yonelimli Programlama - Hafta 13
 * Ornek 5: HashMap ile anahtar-deger eslemesi
 *
 * Amac: "Bir metinde her kelime kac kez geciyor?" sorusunu List ile
 * cozmenin neden zor, Map ile cozmenin neden dogal oldugunu gostermek.
 * Ayrica getOrDefault, merge, containsKey, keySet, values ve entrySet
 * metotlarini tanitmak.
 *
 * Not: HashMap SIRASIZDIR. Cikti sirasinin anlamli olmamasi bir hata
 * degil, sinifin tanimidir. Sirali cikti icin TreeMap kullanilir
 * (bkz. SiraliRehber.java).
 */
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class KelimeSayaci {

    static final String METIN =
            "nesne yonelimli programlama nesne uzerine kuruludur "
          + "nesne veri ve davranis tasir programlama bir tasarim isidir";

    /* Yol 1: iki adimli klasik kalip (containsKey + put). */
    static Map<String, Integer> sayKlasik(String metin) {
        Map<String, Integer> sayac = new HashMap<>();
        for (String k : metin.split(" ")) {
            if (sayac.containsKey(k)) {
                sayac.put(k, sayac.get(k) + 1);
            } else {
                sayac.put(k, 1);
            }
        }
        return sayac;
    }

    /* Yol 2: getOrDefault ile tek satir. */
    static Map<String, Integer> sayKisa(String metin) {
        Map<String, Integer> sayac = new HashMap<>();
        for (String k : metin.split(" ")) {
            sayac.put(k, sayac.getOrDefault(k, 0) + 1);
        }
        return sayac;
    }

    /* Yol 3: merge ile deyimsel (idiomatic) yazim. */
    static Map<String, Integer> sayMerge(String metin) {
        Map<String, Integer> sayac = new HashMap<>();
        for (String k : metin.split(" ")) {
            sayac.merge(k, 1, Integer::sum);
        }
        return sayac;
    }

    public static void main(String[] args) {
        System.out.println("Metin (" + METIN.split(" ").length + " kelime):");
        for (String parca : METIN.split("(?<=\\G.{56}\\S*\\s)")) {
            System.out.println("  " + parca.trim());
        }
        System.out.println();

        Map<String, Integer> a = sayKlasik(METIN);
        Map<String, Integer> b = sayKisa(METIN);
        Map<String, Integer> c = sayMerge(METIN);
        System.out.println("=== Uc yol da ayni sonucu verir ===");
        System.out.println("  klasik.equals(kisa)  = " + a.equals(b));
        System.out.println("  kisa.equals(merge)   = " + b.equals(c));
        System.out.println("  farkli anahtar sayisi = " + a.size());

        System.out.println("\n=== HashMap sirasiz gezilir (entrySet) ===");
        for (Map.Entry<String, Integer> e : c.entrySet()) {
            System.out.printf("  %-14s -> %d%n", e.getKey(), e.getValue());
        }

        System.out.println("\n=== Ayni veri TreeMap'te: anahtarlar sirali ===");
        Map<String, Integer> sirali = new TreeMap<>(c);
        for (Map.Entry<String, Integer> e : sirali.entrySet()) {
            System.out.printf("  %-14s -> %d%n", e.getKey(), e.getValue());
        }

        System.out.println("\n=== Tekil sorgular ===");
        System.out.println("  get(\"nesne\")            = " + c.get("nesne"));
        System.out.println("  get(\"yok-boyle-kelime\")  = " + c.get("yok-boyle-kelime"));
        System.out.println("  getOrDefault(\"yok\", 0)  = " + c.getOrDefault("yok", 0));
        System.out.println("  containsKey(\"tasarim\")  = " + c.containsKey("tasarim"));
        System.out.println("  containsValue(3)         = " + c.containsValue(3));

        System.out.println("\n=== En cok gecen kelime ===");
        String enCok = null;
        int enBuyuk = -1;
        for (Map.Entry<String, Integer> e : sirali.entrySet()) {
            if (e.getValue() > enBuyuk) {
                enBuyuk = e.getValue();
                enCok = e.getKey();
            }
        }
        System.out.println("  " + enCok + " (" + enBuyuk + " kez)");

        System.out.println("\n=== put ayni anahtara yazarsa ESKI deger doner ===");
        Integer onceki = c.put("nesne", 99);
        System.out.println("  onceki deger = " + onceki + " , yeni deger = " + c.get("nesne"));
        System.out.println("  Map'te bir anahtar en fazla BIR kez bulunur.");
    }
}
