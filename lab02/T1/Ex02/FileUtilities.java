package Ex02;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileUtilities implements FileUtilitiesInterface {

     public List<String> readWordList(String filename) {
        List<String> words = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            line = br.readLine();
            while (line != null) {
                String[] parts = line.split("[,; ]+");
                for (String word : parts) {
                    if (!word.isEmpty() && word.length() >= 3) {
                        words.add(word.toUpperCase());
                    }
                }
                line = br.readLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o ficheiro: " + filename);
            System.exit(1);
        }
        return words;
    }

    public int saveToFile(String filename, char[][] grid, List<String> words) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (char[] row : grid) {
                bw.write(row);
                bw.newLine();
            }
            for (String word : words) {
                bw.write(word);
                bw.newLine();
            }
            return 1;
        } catch (IOException e) {
            return 0;
        }
        
    }
}
