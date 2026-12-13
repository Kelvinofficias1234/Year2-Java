import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class VerseManager implements FileOperations {
    private static final String FILE_NAME = "verses.txt";
    private static final String DELIMITER = "|";
    private final List<QuranVerse> verses;

    public VerseManager() {
        this.verses = new ArrayList<>();
        try {
            this.verses.addAll(readFromFile());
        } catch (IOException e) {
            System.err.println("Could not load verses from " + FILE_NAME + ": " + e.getMessage());
        }
    }

    public int getNextId() {
        int maxId = 0;
        for (QuranVerse v : verses) {
            if (v.getId() > maxId) {
                maxId = v.getId();
            }
        }
        return maxId + 1;
    }

    public void addVerse(String surahName, String verseNumber, String verseText, String reflection) throws IOException {
        QuranVerse verse = new QuranVerse(
                getNextId(),
                sanitizeField(surahName),
                sanitizeField(verseNumber),
                sanitizeField(verseText),
                sanitizeField(reflection)
        );
        verses.add(verse);
        saveToFile(verses);
    }

    public boolean updateReflection(int verseId, String newReflection) throws IOException {
        for (QuranVerse v : verses) {
            if (v.getId() == verseId) {
                v.setReflection(sanitizeField(newReflection));
                saveToFile(verses);
                return true;
            }
        }
        return false;
    }

    public List<QuranVerse> searchVerses(String query) {
        List<QuranVerse> results = new ArrayList<>();
        if (query == null || query.isBlank()) {
            results.addAll(verses);
            return results;
        }
        String lower = query.trim().toLowerCase();
        for (QuranVerse v : verses) {
            String surah = v.getSurahName() != null ? v.getSurahName().toLowerCase() : "";
            String text = v.getVerseText() != null ? v.getVerseText().toLowerCase() : "";
            String refl = v.getReflection() != null ? v.getReflection().toLowerCase() : "";
            if (surah.contains(lower) || text.contains(lower) || refl.contains(lower)) {
                results.add(v);
            }
        }
        return results;
    }

    public List<QuranVerse> getAllVerses() {
        return new ArrayList<>(verses);
    }

    @Override
    public void saveToFile(List<QuranVerse> verseList) throws IOException {
        File file = new File(FILE_NAME);
        try (
            FileOutputStream fos = new FileOutputStream(file);
            OutputStreamWriter osw = new OutputStreamWriter(fos, StandardCharsets.UTF_8);
            BufferedWriter writer = new BufferedWriter(osw)
        ) {
            for (QuranVerse v : verseList) {
                String line = v.getId() + DELIMITER
                        + sanitizeField(v.getSurahName()) + DELIMITER
                        + sanitizeField(v.getVerseNumber()) + DELIMITER
                        + sanitizeField(v.getVerseText()) + DELIMITER
                        + sanitizeField(v.getReflection());
                writer.write(line);
                writer.newLine();
            }
        }
    }

    @Override
    public List<QuranVerse> readFromFile() throws IOException {
        List<QuranVerse> loaded = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return loaded;
        }

        try (
            FileInputStream fis = new FileInputStream(file);
            InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
            BufferedReader reader = new BufferedReader(isr)
        ) {
            String line;
            int fallbackId = 1;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                QuranVerse parsed = parseLine(line, fallbackId++);
                if (parsed != null) {
                    loaded.add(parsed);
                }
            }
        }
        return loaded;
    }

    @Override
    public void deleteFromFile(int verseId) throws IOException {
        verses.removeIf(v -> v.getId() == verseId);
        saveToFile(verses);
    }

    private QuranVerse parseLine(String line, int fallbackId) {
        if (line.contains(DELIMITER)) {
            String[] parts = line.split("\\|", -1);
            int id = parseIntSafe(parts.length > 0 ? parts[0].trim() : "", fallbackId);
            String surah = parts.length > 1 ? parts[1].trim() : "";
            String verseNum = parts.length > 2 ? parts[2].trim() : "";
            String text = parts.length > 3 ? parts[3].trim() : "";
            String reflection = parts.length > 4 ? parts[4].trim() : "";
            return new QuranVerse(id, surah, verseNum, text, reflection);
        } else {
            // Fallback support for space-separated legacy lines
            String[] tokens = line.trim().split("\\s+", 4);
            int id = parseIntSafe(tokens.length > 0 ? tokens[0] : "", fallbackId);
            String surah = tokens.length > 1 ? tokens[1] : "";
            String verseNum = tokens.length > 2 ? tokens[2] : "";
            String rest = tokens.length > 3 ? tokens[3] : "";
            return new QuranVerse(id, surah, verseNum, rest, "");
        }
    }

    private int parseIntSafe(String raw, int fallback) {
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    private String sanitizeField(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("|", "/").replace("\r", " ").replace("\n", " ").trim();
    }
}