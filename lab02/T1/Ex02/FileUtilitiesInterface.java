package Ex02;
import java.util.List;

public interface FileUtilitiesInterface {
    List<String> readWordList(String filename);
    int saveToFile(String filename, char[][] grid, List<String> words);
}
