package io.javalab.launcher;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Entry point for Java Laboratory Launcher.
 *
 * Modes:
 *   (no args)                        Launch interactive Lanterna TUI
 *   --sync [--verbose | --quiet]     Scan repository and update target/targets.manifest
 *   --list                           Print discovered targets from manifest
 *   --compile <query>                Compile the top matching target in isolation
 *   --run <query> [-- args...]       Compile and run the top matching target in its project directory
 *   --run-file <path> [-- args...]   Compile and run a specific .java file in its project directory
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) throws Exception {
        Path repoRoot = Path.of(System.getProperty("javalab.root", System.getProperty("user.dir")))
                .toAbsolutePath()
                .normalize();

        ProjectScanner scanner = new ProjectScanner(repoRoot);
        ProjectRunner runner = new ProjectRunner(repoRoot);

        if (args.length > 0) {
            switch (args[0]) {
                case "--sync" -> {
                    boolean verbose = true;
                    for (int i = 1; i < args.length; i++) {
                        if ("--quiet".equals(args[i]) || "-q".equals(args[i])) {
                            verbose = false;
                        } else if ("--verbose".equals(args[i]) || "-v".equals(args[i])) {
                            verbose = true;
                        }
                    }
                    scanner.scanAndWriteManifest(verbose, System.out);
                    return;
                }
                case "--list" -> {
                    List<TargetEntry> targets = ensureTargets(scanner);
                    for (TargetEntry t : targets) {
                        System.out.println(t.toManifestLine());
                    }
                    return;
                }
                case "--compile" -> {
                    if (args.length < 2) {
                        System.err.println("Kullanim: --compile <hedef-arama>");
                        System.exit(2);
                    }
                    TargetEntry target = resolveSingleTarget(scanner, args[1]);
                    ProjectRunner.CompileResult res = runner.compile(target);
                    System.out.println("Hedef  : " + target.getDisplayName());
                    System.out.println("Dizin  : " + target.resolveWorkingDir(repoRoot));
                    System.out.println("Durum  : " + (res.success() ? "BASARILI" : "HATA"));
                    if (!res.output().isBlank()) {
                        System.out.println(res.output());
                    }
                    System.exit(res.success() ? 0 : 1);
                }
                case "--run" -> {
                    if (args.length < 2) {
                        System.err.println("Kullanim: --run <hedef-arama> [-- arg1 arg2 ...]");
                        System.exit(2);
                    }
                    TargetEntry target = resolveSingleTarget(scanner, args[1]);
                    List<String> progArgs = new ArrayList<>();
                    boolean collecting = false;
                    for (int i = 2; i < args.length; i++) {
                        if (!collecting && "--".equals(args[i])) {
                            collecting = true;
                            continue;
                        }
                        progArgs.add(args[i]);
                    }
                    ProjectRunner.CompileResult res = runner.compile(target);
                    if (!res.success()) {
                        System.err.println("Derleme hatasi (" + target.getDisplayName() + "):");
                        System.err.println(res.output());
                        System.exit(1);
                    }
                    int exitCode = runner.runInteractive(target, res.classpath(), progArgs);
                    System.exit(exitCode);
                }
                case "--run-file" -> {
                    if (args.length < 2) {
                        System.err.println("Kullanim: --run-file <dosya-yolu> [-- arg1 arg2 ...]");
                        System.exit(2);
                    }
                    Path rawPath = Path.of(args[1]);
                    Path targetFile = (rawPath.isAbsolute() ? rawPath : repoRoot.resolve(rawPath))
                            .toAbsolutePath()
                            .normalize();
                    if (!Files.isRegularFile(targetFile) || !targetFile.getFileName().toString().endsWith(".java")) {
                        System.err.println("Gecerli bir .java dosyasi bulunamadi: " + targetFile);
                        System.exit(1);
                    }
                    JavaSourceInspector.SourceInfo info = JavaSourceInspector.inspect(targetFile);
                    if (!info.hasMain()) {
                        System.err.println("Bu dosyada calistirilabilir main metodu bulunamadi: "
                                + targetFile.getFileName());
                        System.exit(1);
                    }
                    TargetEntry target = resolveTargetByFile(scanner, runner, targetFile);
                    if (target == null) {
                        System.err.println("Dosya icin calistirilabilir hedef bulunamadi: " + targetFile);
                        System.exit(1);
                    }
                    List<String> progArgs = collectProgramArgs(args, 2);
                    ProjectRunner.CompileResult res = runner.compile(target);
                    if (!res.success()) {
                        System.err.println("Derleme hatasi (" + target.getDisplayName() + "):");
                        System.err.println(res.output());
                        System.exit(1);
                    }
                    int exitCode = runner.runInteractive(target, res.classpath(), progArgs);
                    System.exit(exitCode);
                }
                default -> {
                    System.err.println("Bilinmeyen secenek: " + args[0]);
                    System.exit(2);
                }
            }
        }

        List<TargetEntry> targets = ensureTargets(scanner);
        List<String> categories = scanner.discoverRootCategories();
        LauncherTui tui = new LauncherTui(repoRoot, scanner, runner, categories, targets);
        tui.start();
    }

    private static List<TargetEntry> ensureTargets(ProjectScanner scanner) throws Exception {
        List<TargetEntry> targets = scanner.readManifest();
        if (targets.isEmpty()) {
            targets = scanner.scanAndWriteManifest(false, null).targets();
        }
        return targets;
    }

    static TargetEntry resolveTargetByFile(ProjectScanner scanner, ProjectRunner runner, Path targetFile)
            throws Exception {
        List<TargetEntry> targets = ensureTargets(scanner);
        for (TargetEntry t : targets) {
            if (runner.matchesJavaFile(t, targetFile)) {
                return t;
            }
        }
        // Fallback: rescan repository in case the file was newly added after last manifest sync
        List<TargetEntry> freshTargets = scanner.scanAndWriteManifest(false, null).targets();
        for (TargetEntry t : freshTargets) {
            if (runner.matchesJavaFile(t, targetFile)) {
                return t;
            }
        }
        return null;
    }

    private static List<String> collectProgramArgs(String[] args, int startIndex) {
        List<String> progArgs = new ArrayList<>();
        boolean collecting = false;
        for (int i = startIndex; i < args.length; i++) {
            if (!collecting && "--".equals(args[i])) {
                collecting = true;
                continue;
            }
            progArgs.add(args[i]);
        }
        return progArgs;
    }

    private static TargetEntry resolveSingleTarget(ProjectScanner scanner, String query) throws Exception {
        List<TargetEntry> targets = ensureTargets(scanner);
        // Prefer exact match on mainClass or displayName first
        for (TargetEntry t : targets) {
            if (t.getMainClass().equals(query) || t.getDisplayName().equalsIgnoreCase(query)) {
                return t;
            }
        }
        List<FuzzyMatcher.ScoredTarget> ranked = FuzzyMatcher.filterAndRank(targets, query);
        if (ranked.isEmpty()) {
            System.err.println("Eslesen hedef bulunamadi: " + query);
            System.exit(1);
        }
        return ranked.get(0).target();
    }
}
