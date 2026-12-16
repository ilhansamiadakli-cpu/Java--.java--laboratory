/*
 * Nesne Yonelimli Programlama - Hafta 13
 * Ornek 6: Uc Map gerceklemesinin siralama davranisi
 *
 * Amac: HashMap, LinkedHashMap ve TreeMap'e AYNI verinin AYNI sirayla
 * konulmasi durumunda cikti sirasinin nasil degistigini gostermek ve
 * TreeMap'in siraliligindan dogan ek yetenekleri (firstKey, lastKey,
 * headMap, tailMap, ceilingKey) tanitmak.
 */
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class SiraliRehber {

    static final String[][] KAYITLAR = {
        {"Zeynep Kaya",   "0532 111 22 33"},
        {"Ayse Yilmaz",   "0533 222 33 44"},
        {"Mehmet Demir",  "0534 333 44 55"},
        {"Can Ozturk",    "0535 444 55 66"},
        {"Elif Sahin",    "0536 555 66 77"},
    };

    static void doldur(Map<String, String> m) {
        for (String[] k : KAYITLAR) {
            m.put(k[0], k[1]);
        }
    }

    static void yazdir(String baslik, Map<String, String> m) {
        System.out.println(baslik);
        for (Map.Entry<String, String> e : m.entrySet()) {
            System.out.printf("    %-14s %s%n", e.getKey(), e.getValue());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("Ekleme sirasi: Zeynep, Ayse, Mehmet, Can, Elif");
        System.out.println();

        Map<String, String> hash = new HashMap<>();
        Map<String, String> linked = new LinkedHashMap<>();
        TreeMap<String, String> tree = new TreeMap<>();
        doldur(hash);
        doldur(linked);
        doldur(tree);

        yazdir("=== HashMap: sira YOK (hash degerine gore) ===", hash);
        yazdir("=== LinkedHashMap: EKLEME sirasi korunur ===", linked);
        yazdir("=== TreeMap: ANAHTAR sirasi (alfabetik) ===", tree);

        System.out.println("=== TreeMap'in siraliliktan dogan metotlari ===");
        System.out.println("  firstKey()        = " + tree.firstKey());
        System.out.println("  lastKey()         = " + tree.lastKey());
        System.out.println("  ceilingKey(\"D\")   = " + tree.ceilingKey("D"));
        System.out.println("  floorKey(\"D\")     = " + tree.floorKey("D"));
        System.out.println("  headMap(\"E\")      = " + tree.headMap("E").keySet());
        System.out.println("  tailMap(\"M\")      = " + tree.tailMap("M").keySet());

        System.out.println("\n=== Uc kap ayni icerige sahip mi? ===");
        System.out.println("  hash.equals(tree)   = " + hash.equals(tree));
        System.out.println("  linked.equals(tree) = " + linked.equals(tree));
        System.out.println("  Icerik ayni; yalnizca GEZINME SIRASI farkli.");

        System.out.println("\n=== Bedeli ne? ===");
        System.out.println("  HashMap       get/put  O(1)  ortalama, sira yok");
        System.out.println("  LinkedHashMap get/put  O(1)  ortalama, ek zincir");
        System.out.println("  TreeMap       get/put  O(log n),       hep sirali");
        System.out.println("  Siralamayi bedava almiyorsunuz; ihtiyaciniz varsa alin.");
    }
}
