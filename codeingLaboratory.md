# Coding Laboratory — Evrensel Kurulum Prompt Rehberi

Yeni bir programlama dili öğrenirken (C, C++, C#, Python, Go, Rust vb.) bu repodaki **izole derleme + TUI Launcher + Makefile + VS Code Code Runner + AI Öğrenme Koçu** düzenini sıfırdan ve tek seferde kurdurmak için hazırlanmış hazır prompt şablonlarıdır.

> **Nasıl kullanılır?** Aşağıdaki **1. Ana Kurulum Prompt'u** bölümünü kopyala, `[DİL]` ve ilgili alanları doldurup Gemini, ChatGPT veya Claude'a yapıştır.

---

## 1. Ana Kurulum Prompt'u (Her Dil İçin Evrensel Şablon)

```text
Bu boş (veya mevcut) repoda [DİL] öğrenmek için modüler, izole derlemeli ve tek tuşla çalıştırılabilir bir "Coding Laboratory" altyapısı kurmanı istiyorum.

### 1. Klasör Yapısı ve Kurallar
- Kök kategoriler otomatik keşfedilsin (ör. `Denemeler/`, `Egitim/`, `Dersler/`).
- Tarama ve temizlik dışı tutulacak dizinler: `tools/`, `target/`, `build/`, `out/`, `bin/`, `.git/`, `.vscode/`, IDE proje klasörleri ve `.` ile başlayan tüm gizli klasörler.
- Tüm klasör ve kaynak dosya adları tutarlı (ör. `Hafta_01_ders`, `Hafta_01_lab`, küçük harf `src/`) ve mümkünse ASCII olsun.
- `.gitignore` dosyası derleme çıktılarını (`bin/`, `build/`, `target/`, `out/`, `*.exe`, `*.o`, `*.class`, `__pycache__/`, `.venv/`, `obj/`), IDE dosyalarını ve `.DS_Store` / `Thumbs.db` dosyalarını hariç tutsun.

### 2. `tools/launcher/` Mimarisi (Tarayıcı + İzole Çalıştırıcı + TUI)
`tools/launcher/` altında projeyi yöneten bağımsız bir başlatıcı aracı oluştur:
- **Otomatik Keşif (`ProjectScanner`):**
  - Hem basit klasör yapılarını (doğrudan kaynak dosyaları veya `src/` altı) hem de dilin standart proje yapısını (ör. CMake, `.csproj`, `pyproject.toml`, `pom.xml`, `Cargo.toml`) otomatik tanısın.
  - Çalıştırılabilir giriş noktası (`main` fonksiyonu / `if __name__ == "__main__":` vb.) içeren her dosyayı ayrı bir hedef olarak `target/targets.manifest` dosyasına kaydetsin.
- **Tam İzolasyon (`ProjectRunner`):**
  - Her hedef kendi projesinin içindeki izole çıktı dizinine (`<proje>/bin/.launcher/<hedef>/` veya dilin eşdeğeri) derlensin.
  - Aynı klasördeki başka bir dosyada sözdizimi/derleme hatası olsa bile sağlam olan hedef sorunsuz derlenip çalışsın.
- **Çalışma Dizini Garantisi (`cwd`):**
  - Bir hedef çalıştırıldığında çocuk sürecin çalışma dizini **kesinlikle hedefin kendi proje klasörü** olsun (böylece `veri.txt`, `data.csv` gibi göreli dosya yolları her zaman doğru çalışır).
  - Standart girdi/çıktı doğrudan terminale bağlansın (`inheritIO` / etkileşimli stdin desteği).
- **Etkileşimli TUI Menü:**
  - Türkçe karakter normalizasyonlu (`çğıöşü` -> `cgiosu`) anlık arama (fuzzy search), kategori sekmeleri, sağ önizleme paneli (derleme durumu, klasördeki dosyalar, son hata çıktısı) ve CLI argüman kutusu içersin.
- **CLI Modları (Zorunlu):**
  - `(argümansız)` -> Etkileşimli TUI menüsünü açar.
  - `--sync [--verbose | --quiet]` -> Repoyu tarar, `target/targets.manifest` dosyasını günceller.
  - `--list` -> Bulunan hedefleri listeler.
  - `--compile <sorgu>` -> Eşleşen hedefi izole derler.
  - `--run <sorgu> [-- arg1 ...]` -> Eşleşen hedefi derler ve kendi çalışma dizininde çalıştırır.
  - `--run-file <dosya-yolu> [-- arg1 ...]` -> Verilen kaynak dosyasını TUI ile birebir aynı izolasyon ve çalışma dizini garantisiyle derler/çalıştırır. Dosya manifest'te yoksa otomatik yeniden tarama yapsın; giriş noktası (`main`) yoksa anlaşılır Türkçe hata verip çıkış kodu `1` dönsün.

### 3. `makefile` Otomasyonu
Kök dizinde şu hedefleri içeren bir `makefile` oluştur:
- `make` / `make run`: Gerekirse `tools/launcher` aracını derler, `--sync --quiet` çalıştırır ve TUI menüsünü açar.
- `make build-launcher`: Yalnızca `tools/launcher` aracını derler/hazırlar.
- `make sync`: Detaylı tarama yapar ve manifest'i günceller.
- `make clean`: Derleme çıktılarını temizler (IDE klasörlerini ve `.git` dizinini korur).
- `make lg`: Kuruluysa `lazygit` açar.
- `make push`: Otomatik add/commit yapmadan yalnızca mevcut commit'leri `git push` ile gönderir.
- `make help`: Kullanılabilir komutları listeler.

### 4. VS Code & Code Runner Entegrasyonu (`.vscode/settings.json`)
VS Code'da sağ üstteki Play tuşu (**Run Code**) ve kısayol (`Ctrl+Alt+N` / `^⌥N`) basıldığında karmaşık bash komutları çalıştırmak yerine doğrudan `tools/launcher --run-file "$fullFileName"` çağıracak şekilde `.vscode/settings.json` hazırla:
- `launcher` derlenmemişse (ör. `make clean` sonrası) önce otomatik `make build-launcher` çalıştırsın.
- `code-runner.showRunIconInEditorTitleMenu: true`
- `code-runner.saveFileBeforeRun: true`
- `code-runner.runInTerminal: true`
- `code-runner.clearPreviousOutput: true`
- `code-runner.preserveFocus: false` (terminalden kullanıcı girdisi alabilmek için)

### 5. Dokümantasyon ve Doğrulama
- Kurulum, kısayollar ve mimariyi açıklayan temiz bir `README.md` yaz.
- Kurulum sonunda en az 3 gerçek senaryo ile (basit dosya, yardımcı modüllü/paketli dosya, giriş noktası olmayan yardımcı dosya) hem birim testlerini hem `--run-file` uçtan uca testlerini çalıştırıp doğrula.

Hedef dil: [DİL]
İşletim sistemi: [macOS / Linux / Windows (WSL)]
```

---

## 2. Dil Bazlı Hızlı Uyarlama Notları

Ana prompt'un sonuna öğreneceğin dile göre aşağıdaki bloklardan birini ekleyebilirsin:

### C / C++
```text
Dil özel kuralları (C / C++):
- Derleyici: `clang` / `clang++` (veya `gcc` / `g++`), standart: `-std=c17` (C) veya `-std=c++20` (C++), uyarılar: `-Wall -Wextra`.
- Basit projeler: `int main(` içeren her `.c` / `.cpp` dosyası ayrı hedef olsun; aynı klasördeki `main` içermeyen `.c` / `.cpp` yardımcı dosyaları ve `.h` / `.hpp` başlıkları derlemeye dahil edilsin.
- Çoklu/CMake projeleri: `CMakeLists.txt` varsa izole `build/` dizininde `cmake` ile derlensin.
- Çıktı ikilisi `<proje>/bin/.launcher/<hedef>` olarak üretilsin ve çalışma dizini `<proje>` olacak şekilde çalıştırılsın.
- `tools/launcher` aracı Python (standart kütüphane + `curses` veya `textual`) ya da Go (`bubbletea`) ile tek bağımlılıksız çalıştırılabilir olarak yazılabilir.
```

### C# (.NET)
```text
Dil özel kuralları (C# / .NET):
- Araç zinciri: `.NET SDK` (`dotnet build`, `dotnet run`).
- Proje keşfi: Her `.csproj` dosyası bir proje hedefi olsun; ayrıca `.csproj` olmadan tek dosya denemeleri (`.cs` top-level statements veya `static void Main`) için `tools/launcher` geçici/izole bir `.csproj` ile `<proje>/bin/.launcher/<hedef>/` altında derleme yapabilsin.
- `make clean`: `bin/` ve `obj/` klasörlerini temizlesin.
- `.gitignore`: `bin/`, `obj/`, `.vs/`, `*.user` dahil olsun.
```

### Python
```text
Dil özel kuralları (Python):
- Çalıştırıcı: Proje kökünde `.venv` varsa öncelikli olarak `.venv/bin/python`, yoksa sistem `python3`.
- Keşif: `if __name__ == "__main__":` içeren veya doğrudan çalıştırılabilir `.py` dosyaları hedef olarak taransın (`__init__.py` ve `test_*.py` isteğe bağlı ayrılabilir).
- İzolasyon: `--compile` modu `python -m py_compile` ile sözdizimi doğrulaması yapsın; `--run` ve `--run-file` modu `PYTHONPATH` değerini projenin kaynak köküne ayarlayıp çalışma dizinini (`cwd`) projenin kendi klasörü yaparak çalıştırsın.
- `make clean`: `__pycache__/`, `*.pyc`, `.pytest_cache/`, `target/` klasörlerini temizlesin.
```

### Go / Rust (Kısa Ek)
```text
Dil özel kuralları (Go / Rust):
- Go: `package main` ve `func main()` içeren dosyalar hedef olsun; `go.mod` varsa proje bazlı, yoksa izole `go build -o <proje>/bin/.launcher/<hedef>` ile derlensin.
- Rust: `Cargo.toml` varsa `cargo build --bin <ad>` / `cargo run --bin <ad>`, tek `.rs` dosyaları için `rustc -o <proje>/bin/.launcher/<hedef>` kullanılsın.
```

---

## 3. Öğrenme Koçu + Türkçe Commit Standardı Prompt'u (`GEMINI.md` / `CLAUDE.md`)

Yeni repoda AI'ın sana ödevleri doğrudan çözmek yerine koçluk yapması ve "commit at" dediğinde Türkçe standartla otomatik commit atması için bu prompt'u kullan:

```text
Repo kökünde `GEMINI.md` (veya kullandığım araca göre `CLAUDE.md` / `AGENTS.md`) adında bir kural dosyası oluştur ve şu kuralları ekle:

1. Rol: Bu repoda [DİL] öğrenme koçumsun. Amacın işi benim yerime yapmak değil, hataları anlayarak kendi başıma çözmemi sağlamak.
2. Doğrudan tam kod ve hazır düzeltme yasak: Hatanın nedenini (derleyici kuralı, bellek/referans davranışı, dil mantığı) kısaca Türkçe açıkla ve benim düzeltmem için yol gösterici ipucu ver.
3. Kendiliğinden soru/quiz sorma: Yalnızca ben açıkça istediğimde sınav/test sorusu üret.
4. Zorlanılan kısımları analiz et: Tekrar eden mantık hatalarımı fark ettiğinde kısaca belirt.
5. Kural yönetimi protokolü: Yeni bir çalışma kuralı söylediğimde dosyaya yazmadan önce "Bu kuralı kalıcı olarak kaydedeyim mi, yoksa sadece bu sohbet için geçici mi olsun?" diye sor.
6. Türkçe Commit Standardı: Kullanıcı "commit at" dediğinde `git status` ve `git diff` ile tüm değişiklikleri tara, mantıksal gruplara ayırıp şu öneklerle kısa Türkçe commit'ler at:
   - `ders: <mesaj>` — Ders notları ve ders içi örnek kodlar
   - `lab: <mesaj>` — Laboratuvar ödevleri ve görev çözümleri
   - `deneme: <mesaj>` — `Denemeler/` altındaki kişisel pratikler
   - `egitim: <mesaj>` — `Egitim/` altındaki çalışma modülleri
   - `arac: <mesaj>` — `tools/launcher`, `makefile`, `.vscode/` altyapı değişiklikleri
   - `duzen: <mesaj>` — Klasör/dosya isimlendirme, temizlik, `.gitignore`
   - `dokuman: <mesaj>` — `README.md`, kural dosyaları ve dokümantasyon
```

---

## 4. Mevcut Bir Repoya Sonradan Ekleme (Modüler Mini Prompt'lar)

### Sadece Code Runner + `--run-file` Bağlama
```text
Mevcut `tools/launcher` aracına `--run-file <dosya-yolu>` CLI modu ekle (TUI ile birebir aynı izole derleme ve çalışma dizini garantisiyle, yeni dosyaları otomatik yeniden tarayarak). Ardından `.vscode/settings.json` içinde Code Runner'ın ilgili dil komutunu doğrudan bu `--run-file "$fullFileName"` moduna bağla ve en az 3 senaryo ile test edip doğrula.
```

### Sadece Repo Hijyeni ve Düzenleme
```text
Hiçbir dosyayı silmeden önce repoyu tara:
1. Klasör ve dosya isimlendirme tutarsızlıklarını (sıfır dolgusu, büyük/küçük harf, Türkçe karakterler) raporla.
2. `.gitignore` eklenmeden önce git takibinde kalmış `.DS_Store` veya derleme artıklarını tespit et.
3. Onayımı aldıktan sonra `git mv` ve `git rm --cached` ile temizleyip referansları güncelle.
```
