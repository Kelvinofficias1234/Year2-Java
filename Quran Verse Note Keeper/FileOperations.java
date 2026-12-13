import java.io.IOException;
import java.util.List;

public interface FileOperations {
    void saveToFile(List<QuranVerse> verses) throws IOException;
    List<QuranVerse> readFromFile() throws IOException;
    void deleteFromFile(int verseId) throws IOException;
}