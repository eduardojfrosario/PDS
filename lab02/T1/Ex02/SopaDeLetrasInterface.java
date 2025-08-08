package Ex02;
import java.util.List;
public interface SopaDeLetrasInterface {
    int getSize();
    char[][] getGrid();
    void generateSopaDeLetras(List<String> words);
    void printGrid();
    void printWords();
    int saveToFile(String filename);
}
